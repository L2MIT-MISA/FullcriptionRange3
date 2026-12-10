package mg.scolarite.inscription.admin.servlet;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.inscription.admin.modele.Etudiant;
import mg.scolarite.inscription.admin.service.InscritException;
import mg.scolarite.inscription.admin.service.InscritL1Service;
import mg.scolarite.inscription.admin.service.InscritM1Service;
import mg.scolarite.inscription.admin.service.ProviderService;
import mg.scolarite.inscription.admin.service.ServiceInscrit;

@WebServlet(name = "AdminInscriptionServlet", urlPatterns = "/admin/inscrits")
public class AdminInscriptionServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    
    private static final String VUE_LISTE = "/admin/inscrits.jsp";
    
    private static final String VUE_DETAIL = "/admin/detail.jsp";
    
    private static final String VUE_AJOUT = "/admin/ajouter.jsp";

    
    private final InscritL1Service serviceL1 = ProviderService.getInscritL1Service();
    
    private final InscritM1Service serviceM1 = ProviderService.getInscritM1Service();

    
    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        
        requete.setCharacterEncoding("UTF-8");
        
        HttpSession session = requete.getSession(true);
        
        String niveau = niveau(requete.getParameter("niveau"));
        String mention = texte(requete.getParameter("mention"));
        String parcours = texte(requete.getParameter("parcours"));
        String action = requete.getParameter("action");

        
        
        requete.setAttribute("csrf", jeton(session));
        requete.setAttribute("niveau", niveau);
        requete.setAttribute("mentionChoisie", mention);
        requete.setAttribute("parcoursChoisi", parcours);
        
        requete.setAttribute("flashOk", messageFlash(requete.getParameter("flash")));
        requete.setAttribute("flashErr", texte(requete.getParameter("erreur")));

        try
        {
            if ("ajouter".equals(action))
            {
                
                requete.setAttribute("mentions", mentions(niveau));
                requete.getRequestDispatcher(VUE_AJOUT).forward(requete, reponse);
                return;
            }

            if ("detail".equals(action))
            {
                
                Etudiant etudiant = etudiant(niveau, identifier(requete.getParameter("id")));
                if (etudiant == null)
                {
                    
                    
                    requete.setAttribute("flashErr", "Étudiant introuvable.");
                }
                else
                {
                    requete.setAttribute("etudiant", etudiant);
                    requete.getRequestDispatcher(VUE_DETAIL).forward(requete, reponse);
                    return;
                }
            }

            
            
            requete.setAttribute("etudiants", etudiants(niveau, mention, parcours));
            requete.setAttribute("mentions", mentions(niveau));
            requete.getRequestDispatcher(VUE_LISTE).forward(requete, reponse);
        }
        catch (InscritException e)
        {
            
            
            requete.setAttribute("flashErr", e.getMessage());
            requete.setAttribute("etudiants", java.util.Collections.emptyList());
            requete.setAttribute("mentions", java.util.Collections.emptyList());
            requete.getRequestDispatcher(VUE_LISTE).forward(requete, reponse);
        }
    }

    
    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        requete.setCharacterEncoding("UTF-8");
        
        
        HttpSession session = requete.getSession(false);
        String jetonAttendu = session == null ? null : (String) session.getAttribute("csrf");
        if (jetonAttendu == null || !jetonAttendu.equals(requete.getParameter("csrf")))
        {
            
            reponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Jeton CSRF invalide.");
            return;
        }

        String niveau = niveau(requete.getParameter("niveau"));
        String action = requete.getParameter("action");

        try
        {
            if ("supprimer".equals(action))
            {
                
                
                boolean supprime = service(niveau).supprimerInscrit(identifier(requete.getParameter("id")));
                
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + (supprime ? "&flash=supprime" : "&erreur=Suppression+impossible"));
                return;
            }

            if ("ajouter".equals(action))
            {
                
                
                Map<String, String> form = new HashMap<>();
                for (String champ : CHAMPS_FORMULAIRE)
                {
                    form.put(champ, texte(requete.getParameter(champ)));
                }
                String erreur = valider(form);
                if (erreur != null)
                {
                    
                    
                    requete.setAttribute("erreur", erreur);
                    requete.setAttribute("form", form);
                    requete.setAttribute("csrf", jetonAttendu);
                    requete.setAttribute("niveau", niveau);
                    requete.setAttribute("mentions", mentions(niveau));
                    requete.getRequestDispatcher(VUE_AJOUT).forward(requete, reponse);
                    return;
                }

                
                
                service(niveau).ajouterInscrit(construire(form, niveau));
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + "&flash=ajoute");
                return;
            }

            
            reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau);
        }
        catch (InscritException e)
        {
            if ("supprimer".equals(action))
            {
                
                
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + "&erreur=" + java.net.URLEncoder.encode(e.getMessage(), "UTF-8"));
                return;
            }
            
            requete.setAttribute("erreur", e.getMessage());
            requete.setAttribute("niveau", niveau);
            requete.setAttribute("mentions", java.util.Collections.emptyList());
            requete.getRequestDispatcher(VUE_AJOUT).forward(requete, reponse);
        }
    }

    
    private static final String[] CHAMPS_FORMULAIRE = {
        "nom", "prenom", "dateNaissance", "lieuNaissance", "nationalite", "sexe",
        "mention", "parcours", "anneeUniv", "adresse", "cin", "email", "telephone",
        "numeroBacc", "anneeBacc", "licence", "anneeLicence", "statutInscription"
    };

    
    private List<Etudiant> etudiants(String niveau, String mention, String parcours)
            throws InscritException
    {
        
        if (mention != null && parcours != null)
        {
            return service(niveau).getInscritByParcours(mention, parcours);
        }
        if (mention != null)
        {
            return service(niveau).getInscritByMention(mention);
        }
        
        return service(niveau).getAllInscrits();
    }

    
    private List<String> mentions(String niveau) throws InscritException
    {
        return service(niveau).getMentions();
    }

    
    private Etudiant etudiant(String niveau, int id) throws InscritException
    {
        return service(niveau).getInscritById(id);
    }

    
    private ServiceInscrit service(String niveau)
    {
        return "M1".equals(niveau) ? serviceM1 : serviceL1;
    }

    
    private Etudiant construire(Map<String, String> form, String niveau)
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom(form.get("nom"));
        etudiant.setPrenom(form.get("prenom"));
        etudiant.setDateNaissance(LocalDate.parse(form.get("dateNaissance")));
        etudiant.setLieuNaissance(form.get("lieuNaissance"));
        etudiant.setNationalite(form.get("nationalite"));
        etudiant.setSexe(form.get("sexe"));
        etudiant.setNiveau(niveau);
        etudiant.setMention(form.get("mention"));
        etudiant.setParcours(form.get("parcours"));
        etudiant.setAnneeUniv(form.get("anneeUniv"));
        etudiant.setAdresse(form.get("adresse"));
        etudiant.setCin(form.get("cin"));
        etudiant.setEmail(form.get("email"));
        etudiant.setTelephone(form.get("telephone"));
        etudiant.setNumeroBacc(form.get("numeroBacc"));
        etudiant.setAnneeBacc(shortOuNull(form.get("anneeBacc")));
        etudiant.setStatutInscription(form.get("statutInscription"));
        etudiant.setLicence(form.get("licence"));
        etudiant.setAnneeLicence(shortOuNull(form.get("anneeLicence")));
        return etudiant;
    }

    
    private String valider(Map<String, String> form)
    {
        
        String[] obligatoires = {"nom", "prenom", "dateNaissance", "lieuNaissance",
                "nationalite", "sexe", "mention", "parcours", "anneeUniv"};
        for (String champ : obligatoires)
        {
            String valeur = form.get(champ);
            if (valeur == null || valeur.isBlank())
            {
                return "Le champ " + champ + " est obligatoire.";
            }
        }
        try
        {
            
            LocalDate.parse(form.get("dateNaissance"));
        }
        catch (DateTimeParseException e)
        {
            return "La date de naissance doit être au format AAAA-MM-JJ.";
        }
        
        if (!validerAnnee(form.get("anneeBacc")) || !validerAnnee(form.get("anneeLicence")))
        {
            return "Les années doivent être comprises entre 1950 et 2100.";
        }
        return null;
    }

    
    private static boolean validerAnnee(String valeur)
    {
        if (valeur == null || valeur.isBlank())
        {
            
            return true;
        }
        try
        {
            short annee = Short.parseShort(valeur);
            return annee >= 1950 && annee <= 2100;
        }
        catch (NumberFormatException e)
        {
            return false;
        }
    }

    
    private static Short shortOuNull(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : Short.valueOf(valeur);
    }

    
    private static String texte(String valeur)
    {
        return valeur == null || valeur.isBlank() ? null : valeur.trim();
    }

    
    private static String niveau(String valeur)
    {
        return "M1".equals(valeur) ? "M1" : "L1";
    }

    
    private static int identifier(String valeur)
    {
        try
        {
            return Integer.parseInt(valeur);
        }
        catch (NumberFormatException e)
        {
            return -1;
        }
    }

    
    private static String messageFlash(String code)
    {
        if ("ajoute".equals(code))
        {
            return "L'étudiant a été ajouté.";
        }
        if ("supprime".equals(code))
        {
            return "L'étudiant a été supprimé.";
        }
        return null;
    }

    
    private static String jeton(HttpSession session)
    {
        String jeton = (String) session.getAttribute("csrf");
        if (jeton == null)
        {
            jeton = UUID.randomUUID().toString();
            session.setAttribute("csrf", jeton);
        }
        return jeton;
    }
}
