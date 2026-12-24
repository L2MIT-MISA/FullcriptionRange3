package mg.scolarite.inscription.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.commun.filtre.AdminAuthFilter;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.modele.AnneeUniversitaire;
import mg.scolarite.commun.modele.EtudiantAutorise;
import mg.scolarite.commun.modele.EtudiantInscrit;
import mg.scolarite.commun.modele.EtudiantReinscription;
import mg.scolarite.commun.service.AdministrateurService;
import mg.scolarite.commun.service.CampagneService;
import mg.scolarite.commun.service.EtudiantAdminService;
import mg.scolarite.commun.service.ListeAdmisService;
import mg.scolarite.inscription.dao.EtudiantL1DaoImpl;
import mg.scolarite.inscription.service.InscritException;
import mg.scolarite.inscription.service.InscritL1Service;
import mg.scolarite.inscription.service.InscritM1Service;
import mg.scolarite.inscription.service.ProviderService;

@WebServlet(name = "AdminPortailServlet", urlPatterns = {
    "/admin", "/admin/tableau-de-bord", "/admin/login", "/admin/logout",
    "/admin/admins", "/admin/liste-admis", "/admin/parametres", "/admin/etudiants"
})
public class AdminPortailServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    private final AdministrateurService administrateurs = new AdministrateurService();
    private final ListeAdmisService admis = new ListeAdmisService();
    private final EtudiantAdminService etudiants = new EtudiantAdminService();
    private final CampagneService campagne = new CampagneService();
    private final InscritL1Service serviceL1 = ProviderService.getInscritL1Service();
    private final InscritM1Service serviceM1 = ProviderService.getInscritM1Service();

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        requete.setCharacterEncoding("UTF-8");
        String chemin = requete.getServletPath();

        if ("/admin/login".equals(chemin))
        {
            if (sessionAdmin(requete) != null)
            {
                reponse.sendRedirect(requete.getContextPath() + "/admin");
                return;
            }
            repete(requete, reponse, "/admin/login.jsp");
            return;
        }

        Administrateur connecte = sessionAdmin(requete);
        if (connecte == null)
        {
            reponse.sendRedirect(requete.getContextPath() + "/admin/login");
            return;
        }

        requete.setAttribute("connecte", connecte);
        requete.setAttribute("section", section(chemin));
        requete.setAttribute("flashOk", message(requete.getParameter("ok")));
        requete.setAttribute("flashErr", requete.getParameter("erreur"));

        try
        {
            if ("/admin/admins".equals(chemin))
            {
                exigerSuperAdmin(connecte);
                requete.setAttribute("administrateurs", administrateurs.lister());
                repete(requete, reponse, "/admin/comptes.jsp");
                return;
            }

            if ("/admin/liste-admis".equals(chemin))
            {
                String niveau = niveau(requete.getParameter("niveau"));
                String mention = texte(requete.getParameter("mention"));
                String recherche = texte(requete.getParameter("recherche"));
                requete.setAttribute("niveau", niveau);
                requete.setAttribute("mentionChoisie", mention);
                requete.setAttribute("recherche", recherche);
                requete.setAttribute("autorises", admis.lister(connecte, niveau, mention, null, recherche));
                requete.setAttribute("mentions", mentions());
                repete(requete, reponse, "/admin/admis.jsp");
                return;
            }

            if ("/admin/etudiants".equals(chemin))
            {
                String source = "reinscription".equals(requete.getParameter("source"))
                        ? "reinscription" : "inscription";
                String niveau = niveau(requete.getParameter("niveau"));
                String mention = texte(requete.getParameter("mention"));
                String recherche = texte(requete.getParameter("recherche"));
                requete.setAttribute("source", source);
                requete.setAttribute("niveau", niveau);
                requete.setAttribute("mentionChoisie", mention);
                requete.setAttribute("recherche", recherche);
                requete.setAttribute("mentions", mentions());
                if ("reinscription".equals(source))
                {
                    exigerSuperAdmin(connecte);
                    requete.setAttribute("etudiants",
                            etudiants.listerEtudiantsReinscription(connecte, recherche));
                }
                else
                {
                    requete.setAttribute("etudiants",
                            etudiants.listerInscrits(connecte, niveau, mention, recherche));
                }
                repete(requete, reponse, "/admin/etudiants.jsp");
                return;
            }

            if ("/admin/parametres".equals(chemin))
            {
                exigerSuperAdmin(connecte);
                Optional<AnneeUniversitaire> annee = campagne.anneeActive();
                requete.setAttribute("annee", annee.orElse(null));
                repete(requete, reponse, "/admin/parametres.jsp");
                return;
            }

            requete.setAttribute("totalInscritsL1", serviceL1.getAllInscrits().size());
            requete.setAttribute("totalInscritsM1", serviceM1.getAllInscrits().size());
            requete.setAttribute("totalAutorises", admis.lister(connecte, null, null, null, null).size());
            requete.setAttribute("totalComptes", connecte.isSuperAdmin()
                    ? administrateurs.lister().size() : 1);
            repete(requete, reponse, "/admin/tableau-de-bord.jsp");
        }
        catch (SQLException | InscritException | IllegalArgumentException e)
        {
            log("Echec de l'affichage du portail administrateur", e);
            requete.setAttribute("flashErr", "Service indisponible ou donnees invalides.");
            repete(requete, reponse, "/admin/tableau-de-bord.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        requete.setCharacterEncoding("UTF-8");
        String chemin = requete.getServletPath();

        if ("/admin/login".equals(chemin))
        {
            try
            {
                Optional<Administrateur> trouve = administrateurs.authentifier(
                        requete.getParameter("identifiant"), requete.getParameter("motDePasse"));
                if (trouve.isEmpty())
                {
                    requete.setAttribute("erreur", "Identifiant ou mot de passe incorrect.");
                    repete(requete, reponse, "/admin/login.jsp");
                    return;
                }
                Administrateur administrateur = trouve.get();
                administrateur.setMotDePasseHash(null);
                HttpSession ancienne = requete.getSession(false);
                if (ancienne != null)
                {
                    ancienne.invalidate();
                }
                HttpSession session = requete.getSession(true);
                session.setAttribute(AdminAuthFilter.SESSION_ADMIN, administrateur);
                reponse.sendRedirect(requete.getContextPath() + "/admin");
            }
            catch (SQLException e)
            {
                log("Echec de la connexion administrateur", e);
                requete.setAttribute("erreur", "Service indisponible.");
                repete(requete, reponse, "/admin/login.jsp");
            }
            return;
        }

        Administrateur connecte = sessionAdmin(requete);
        if (connecte == null)
        {
            reponse.sendRedirect(requete.getContextPath() + "/admin/login");
            return;
        }

        if ("/admin/logout".equals(chemin))
        {
            HttpSession session = requete.getSession(false);
            if (session != null)
            {
                session.invalidate();
            }
            reponse.sendRedirect(requete.getContextPath() + "/admin/login");
            return;
        }

        String action = requete.getParameter("action");
        try
        {
            if ("/admin/admins".equals(chemin))
            {
                exigerSuperAdmin(connecte);
                if ("creer".equals(action))
                {
                    administrateurs.creer(requete.getParameter("identifiant"),
                            requete.getParameter("motDePasse"), requete.getParameter("nom"),
                            requete.getParameter("mention"),
                            requete.getParameter("superAdmin") != null);
                }
                else if ("actif".equals(action) || "inactif".equals(action))
                {
                    administrateurs.changerActif(identifier(requete.getParameter("id")),
                            "actif".equals(action), connecte.getId());
                }
                else
                {
                    throw new IllegalArgumentException("Action inconnue.");
                }
                reponse.sendRedirect(requete.getContextPath() + "/admin/admins?ok=1");
                return;
            }

            if ("/admin/liste-admis".equals(chemin))
            {
                String numero = texte(requete.getParameter("numeroBacc"));
                String niveau = niveau(requete.getParameter("niveau"));
                String mention = texte(requete.getParameter("mention"));
                String parcours = texte(requete.getParameter("parcours"));
                if ("ajouter".equals(action))
                {
                    admis.ajouter(connecte, numero, niveau,
                            texte(requete.getParameter("nom")),
                            texte(requete.getParameter("prenom")),
                            mention, parcours, requete.getParameter("admis") != null);
                }
                else if ("supprimer".equals(action))
                {
                    admis.supprimer(connecte, numero, niveau, mention, parcours);
                }
                else if ("basculer".equals(action))
                {
                    admis.basculer(connecte, numero, niveau, mention, parcours);
                }
                else
                {
                    throw new IllegalArgumentException("Action inconnue.");
                }
                reponse.sendRedirect(requete.getContextPath() + "/admin/liste-admis?ok=1");
                return;
            }

            if ("/admin/parametres".equals(chemin))
            {
                exigerSuperAdmin(connecte);
                String valeur = requete.getParameter("dateLimite");
                OffsetDateTime date = LocalDateTime.parse(valeur, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
                        .atZone(ZoneId.systemDefault()).toOffsetDateTime();
                campagne.definirDateLimite(date);
                reponse.sendRedirect(requete.getContextPath() + "/admin/parametres?ok=1");
                return;
            }

            if ("/admin/etudiants".equals(chemin))
            {
                long id = identifier(requete.getParameter("id"));
                if ("reinscription".equals(requete.getParameter("source")))
                {
                    exigerSuperAdmin(connecte);
                    etudiants.supprimerEtudiantReinscription(connecte, id);
                }
                else
                {
                    etudiants.supprimerInscrit(connecte,
                            niveau(requete.getParameter("niveau")), id);
                }
                reponse.sendRedirect(requete.getContextPath() + "/admin/etudiants?ok=1");
                return;
            }

            throw new IllegalArgumentException("Action inconnue.");
        }
        catch (SQLException | IllegalArgumentException | DateTimeParseException e)
        {
            log("Echec de l'action administrateur", e);
            reponse.sendRedirect(requete.getContextPath() + chemin
                    + "?erreur=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
        }
    }

    private static Administrateur sessionAdmin(HttpServletRequest requete)
    {
        HttpSession session = requete.getSession(false);
        return session == null
                ? null : (Administrateur) session.getAttribute(AdminAuthFilter.SESSION_ADMIN);
    }

    private static void exigerSuperAdmin(Administrateur connecte)
    {
        if (!connecte.isSuperAdmin())
        {
            throw new IllegalArgumentException("Accès réservé au super administrateur.");
        }
    }

    private List<String> mentions() throws SQLException
    {
        try
        {
            return new EtudiantL1DaoImpl().getMentions();
        }
        catch (SQLException e)
        {
            return Collections.emptyList();
        }
    }

    private static String section(String chemin)
    {
        if ("/admin/admins".equals(chemin)) return "comptes";
        if ("/admin/liste-admis".equals(chemin)) return "admis";
        if ("/admin/etudiants".equals(chemin)) return "etudiants";
        if ("/admin/parametres".equals(chemin)) return "parametres";
        return "tableau";
    }

    private static String message(String code)
    {
        return "1".equals(code) ? "Opération effectuée avec succès." : null;
    }

    private static String texte(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }

    private static String niveau(String valeur)
    {
        return "M1".equals(valeur) ? "M1" : "L1";
    }

    private static long identifier(String valeur)
    {
        try
        {
            return Long.parseLong(valeur);
        }
        catch (NumberFormatException e)
        {
            return -1;
        }
    }

    private static void repete(HttpServletRequest requete, HttpServletResponse reponse, String vue)
            throws ServletException, IOException
    {
        requete.getRequestDispatcher(vue).forward(requete, reponse);
    }
}
