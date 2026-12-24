package mg.scolarite.inscription.servlet;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.inscription.modele.Etudiant;
import mg.scolarite.inscription.service.InscritException;
import mg.scolarite.inscription.service.InscritL1Service;
import mg.scolarite.inscription.service.InscritM1Service;
import mg.scolarite.inscription.service.ProviderService;
import mg.scolarite.inscription.service.ServiceInscrit;

@WebServlet(name = "AdminInscriptionServlet", urlPatterns = "/admin/inscrits")
public class AdminInscriptionServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String VUE_LISTE = "/inscription/admin/inscrits.jsp";
    private static final String VUE_DETAIL = "/inscription/admin/detail.jsp";
    private static final String VUE_AJOUT = "/inscription/admin/ajouter.jsp";
    private static final String VUE_MODIFIER = "/inscription/admin/modifier.jsp";
    private static final String VUE_REINITIALISER = "/inscription/admin/reinitialiser.jsp";
    private static final String VUE_CONFIRMER_SUPPRESSION =
            "/inscription/admin/confirmer-suppression.jsp";
    private static final Set<String> SEXES = Set.of("Masculin", "Feminin");
    private static final Set<String> STATUTS =
            Set.of("Inscrit", "En attente", "Annule", "Transfere");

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
        String recherche = texte(requete.getParameter("recherche"));
        String tri = requete.getParameter("tri") == null ? "" : requete.getParameter("tri");
        String action = requete.getParameter("action");

        requete.setAttribute("csrf", jeton(session));
        requete.setAttribute("niveau", niveau);
        requete.setAttribute("mentionChoisie", mention);
        requete.setAttribute("parcoursChoisi", parcours);
        requete.setAttribute("recherche", recherche);
        requete.setAttribute("tri", tri);
        requete.setAttribute("flashOk", messageFlash(requete.getParameter("flash")));
        requete.setAttribute("flashErr", decode(requete.getParameter("erreur")));

        try
        {
            if ("ajouter".equals(action))
            {
                requete.setAttribute("mentions", mentions(niveau));
                requete.getRequestDispatcher(VUE_AJOUT).forward(requete, reponse);
                return;
            }

            if ("reinitialiser".equals(action))
            {
                int l1 = serviceL1.compterDonneesFictives();
                int m1 = serviceM1.compterDonneesFictives();
                requete.setAttribute("fictivesL1", l1);
                requete.setAttribute("fictivesM1", m1);
                requete.setAttribute("totalFictives", l1 + m1);
                requete.getRequestDispatcher(VUE_REINITIALISER).forward(requete, reponse);
                return;
            }

            if ("confirmer_suppression".equals(action))
            {
                Etudiant cible = service(niveau).getInscritById(
                        identifier(requete.getParameter("id")));
                if (cible == null)
                {
                    requete.setAttribute("flashErr", "Etudiant introuvable.");
                }
                else
                {
                    requete.setAttribute("etudiant", cible);
                    requete.getRequestDispatcher(VUE_CONFIRMER_SUPPRESSION)
                            .forward(requete, reponse);
                    return;
                }
            }

            if ("modifier".equals(action))
            {
                Etudiant etudiant = service(niveau).getInscritById(
                        identifier(requete.getParameter("id")));
                if (etudiant == null)
                {
                    requete.setAttribute("flashErr", "Etudiant introuvable.");
                }
                else
                {
                    requete.setAttribute("etudiant", etudiant);
                    requete.setAttribute("form", formulaire(etudiant));
                    requete.setAttribute("mentions", mentions(niveau));
                    requete.getRequestDispatcher(VUE_MODIFIER).forward(requete, reponse);
                    return;
                }
            }

            if ("detail".equals(action))
            {
                Etudiant etudiant = service(niveau).getInscritById(
                        identifier(requete.getParameter("id")));
                if (etudiant == null)
                {
                    requete.setAttribute("flashErr", "Etudiant introuvable.");
                }
                else
                {
                    requete.setAttribute("etudiant", etudiant);
                    requete.getRequestDispatcher(VUE_DETAIL).forward(requete, reponse);
                    return;
                }
            }

            List<Etudiant> liste = trier(etudiants(niveau, mention, parcours, recherche), tri);
            if ("exporter".equals(action))
            {
                exporterCsv(reponse, niveau, liste);
                return;
            }

            requete.setAttribute("etudiants", liste);
            requete.setAttribute("mentions", mentions(niveau));
            requete.setAttribute("totalL1", serviceL1.getAllInscrits().size());
            requete.setAttribute("totalM1", serviceM1.getAllInscrits().size());
            requete.setAttribute("parMention", compterParMention(liste));
            requete.getRequestDispatcher(VUE_LISTE).forward(requete, reponse);
        }
        catch (InscritException e)
        {
            log("Echec de la lecture des inscrits", e);
            requete.setAttribute("flashErr", e.getMessage());
            requete.setAttribute("etudiants", Collections.emptyList());
            requete.setAttribute("mentions", Collections.emptyList());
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
        Map<String, String> form = new HashMap<>();

        try
        {
            if ("charger_exemples".equals(action))
            {
                serviceL1.chargerDonneesExemple();
                serviceM1.chargerDonneesExemple();
                reponse.sendRedirect(requete.getContextPath()
                        + "/admin/inscrits?niveau=" + niveau + "&flash=exemples_charges");
                return;
            }

            if ("reinitialiser_confirmer".equals(action))
            {
                serviceL1.supprimerDonneesFictives();
                serviceM1.supprimerDonneesFictives();
                reponse.sendRedirect(requete.getContextPath()
                        + "/admin/inscrits?niveau=" + niveau + "&flash=reinitialise");
                return;
            }

            if ("supprimer".equals(action))
            {
                boolean supprime = service(niveau).supprimerInscrit(
                        identifier(requete.getParameter("id")));
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + (supprime ? "&flash=supprime" : "&erreur=Suppression impossible"));
                return;
            }

            if ("ajouter".equals(action))
            {
                for (String champ : CHAMPS_FORMULAIRE)
                {
                    form.put(champ, texte(requete.getParameter(champ)));
                }
                String erreur = valider(form, niveau);
                if (erreur != null)
                {
                    preparerFormulaire(requete, niveau, form, jetonAttendu, erreur);
                    requete.getRequestDispatcher(VUE_AJOUT).forward(requete, reponse);
                    return;
                }

                service(niveau).ajouterInscrit(construire(form, niveau));
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + "&flash=ajoute");
                return;
            }

            if ("reinitialiser".equals(action))
            {
                int l1 = serviceL1.compterDonneesFictives();
                int m1 = serviceM1.compterDonneesFictives();
                requete.setAttribute("fictivesL1", l1);
                requete.setAttribute("fictivesM1", m1);
                requete.setAttribute("totalFictives", l1 + m1);
                requete.getRequestDispatcher(VUE_REINITIALISER).forward(requete, reponse);
                return;
            }

            if ("modifier".equals(action))
            {
                for (String champ : CHAMPS_FORMULAIRE)
                {
                    form.put(champ, texte(requete.getParameter(champ)));
                }
                String erreur = valider(form, niveau);
                if (erreur != null)
                {
                    form.put("numeroInscription", texte(requete.getParameter("numeroInscription")));
                    preparerFormulaire(requete, niveau, form, jetonAttendu, erreur);
                    requete.getRequestDispatcher(VUE_MODIFIER).forward(requete, reponse);
                    return;
                }

                Etudiant etudiant = construire(form, niveau);
                etudiant.setNumeroInscription(texte(requete.getParameter("numeroInscription")));
                service(niveau).modifierInscrit(etudiant);
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + "&flash=modifie");
                return;
            }

            reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau);
        }
        catch (InscritException e)
        {
            log("Echec de l'operation sur les inscrits", e);
            if ("supprimer".equals(action) || "charger_exemples".equals(action)
                    || "reinitialiser_confirmer".equals(action))
            {
                reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits?niveau=" + niveau
                        + "&erreur=Operation impossible");
                return;
            }
            boolean modification = "modifier".equals(action);
            if (modification)
            {
                form.put("numeroInscription", texte(requete.getParameter("numeroInscription")));
            }
            preparerFormulaire(requete, niveau, form, jetonAttendu,
                    modification
                            ? "La modification a echoue. Verifiez les informations saisies."
                            : "L'ajout a echoue. Verifiez les informations saisies.");
            requete.getRequestDispatcher(modification ? VUE_MODIFIER : VUE_AJOUT)
                    .forward(requete, reponse);
        }
    }

    private void preparerFormulaire(HttpServletRequest requete, String niveau,
            Map<String, String> form, String csrf, String erreur)
    {
        requete.setAttribute("erreur", erreur);
        requete.setAttribute("form", form);
        requete.setAttribute("csrf", csrf);
        requete.setAttribute("niveau", niveau);
        requete.setAttribute("mentions", Collections.emptyList());
    }

    private Map<String, String> formulaire(Etudiant etudiant)
    {
        Map<String, String> form = new HashMap<>();
        form.put("numeroInscription", etudiant.getNumeroInscription());
        form.put("nom", etudiant.getNom());
        form.put("prenom", etudiant.getPrenom());
        form.put("dateNaissance", etudiant.getDateNaissance() == null
                ? null : etudiant.getDateNaissance().toString());
        form.put("lieuNaissance", etudiant.getLieuNaissance());
        form.put("nationalite", etudiant.getNationalite());
        form.put("sexe", etudiant.getSexe());
        form.put("mention", etudiant.getMention());
        form.put("parcours", etudiant.getParcours());
        form.put("anneeUniv", etudiant.getAnneeUniv());
        form.put("adresse", etudiant.getAdresse());
        form.put("cin", etudiant.getCin());
        form.put("email", etudiant.getEmail());
        form.put("telephone", etudiant.getTelephone());
        form.put("numeroBacc", etudiant.getNumeroBacc());
        form.put("anneeBacc", etudiant.getAnneeBacc() == null
                ? null : etudiant.getAnneeBacc().toString());
        form.put("statutInscription", etudiant.getStatutInscription());
        form.put("licence", etudiant.getLicence());
        form.put("anneeLicence", etudiant.getAnneeLicence() == null
                ? null : etudiant.getAnneeLicence().toString());
        return form;
    }

    private static final String[] CHAMPS_FORMULAIRE = {
        "nom", "prenom", "dateNaissance", "lieuNaissance", "nationalite", "sexe",
        "mention", "parcours", "anneeUniv", "adresse", "cin", "email", "telephone",
        "numeroBacc", "anneeBacc", "licence", "anneeLicence", "statutInscription"
    };

    private List<Etudiant> etudiants(String niveau, String mention, String parcours,
            String recherche) throws InscritException
    {
        List<Etudiant> liste;
        if (recherche != null)
        {
            liste = service(niveau).getInscritByRecherche(recherche);
            if (mention != null)
            {
                liste.removeIf(e -> !mention.equals(e.getMention()));
            }
            if (parcours != null)
            {
                liste.removeIf(e -> !parcours.equals(e.getParcours()));
            }
        }
        else if (mention != null && parcours != null)
        {
            liste = service(niveau).getInscritByParcours(mention, parcours);
        }
        else if (mention != null)
        {
            liste = service(niveau).getInscritByMention(mention);
        }
        else if (parcours != null)
        {
            liste = service(niveau).getInscritByParcours(parcours);
        }
        else
        {
            liste = service(niveau).getAllInscrits();
        }
        return liste;
    }

    private static List<Etudiant> trier(List<Etudiant> liste, String tri)
    {
        List<Etudiant> copie = new ArrayList<>(liste);
        Comparator<Etudiant> comparateur = null;
        if ("nom".equals(tri))
        {
            comparateur = Comparator.comparing(e -> nvl(e.getNom()) + " " + nvl(e.getPrenom()),
                    String.CASE_INSENSITIVE_ORDER);
        }
        else if ("numero".equals(tri))
        {
            comparateur = Comparator.comparing(e -> nvl(e.getNumeroInscription()),
                    String.CASE_INSENSITIVE_ORDER);
        }
        else if ("annee".equals(tri))
        {
            comparateur = Comparator.comparing(e -> nvl(e.getAnneeUniv()),
                    String.CASE_INSENSITIVE_ORDER);
        }
        if (comparateur != null)
        {
            copie.sort(comparateur);
        }
        return copie;
    }

    private static String nvl(String valeur)
    {
        return valeur == null ? "" : valeur;
    }

    private static Map<String, Integer> compterParMention(List<Etudiant> liste)
    {
        Map<String, Integer> compte = new LinkedHashMap<>();
        for (Etudiant etudiant : liste)
        {
            String mention = etudiant.getMention() == null ? "Non renseignée" : etudiant.getMention();
            compte.merge(mention, 1, Integer::sum);
        }
        return compte;
    }

    private void exporterCsv(HttpServletResponse reponse, String niveau, List<Etudiant> liste)
            throws IOException
    {
        reponse.setContentType("text/csv; charset=UTF-8");
        reponse.setHeader("Content-Disposition",
                "attachment; filename=\"inscrits_" + niveau + ".csv\"");
        StringBuilder csv = new StringBuilder();
        csv.append("numero_inscription;nom;prenom;mention;parcours;annee_univ;statut_inscription;numero_bacc\n");
        for (Etudiant e : liste)
        {
            csv.append(eclat(e.getNumeroInscription())).append(';')
               .append(eclat(e.getNom())).append(';')
               .append(eclat(e.getPrenom())).append(';')
               .append(eclat(e.getMention())).append(';')
               .append(eclat(e.getParcours())).append(';')
               .append(eclat(e.getAnneeUniv())).append(';')
               .append(eclat(e.getStatutInscription())).append(';')
               .append(eclat(e.getNumeroBacc())).append('\n');
        }
        reponse.getWriter().write(csv.toString());
    }

    private static String eclat(String valeur)
    {
        String v = nvl(valeur);
        return "\"" + v.replace("\"", "\"\"") + "\"";
    }

    private List<String> mentions(String niveau) throws InscritException
    {
        return service(niveau).getMentions();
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
        etudiant.setStatutInscription(form.get("statutInscription") == null
                ? "Inscrit" : form.get("statutInscription"));
        etudiant.setLicence(form.get("licence"));
        etudiant.setAnneeLicence(shortOuNull(form.get("anneeLicence")));
        return etudiant;
    }

    private String valider(Map<String, String> form, String niveau)
    {
        String[] obligatoires = {"nom", "prenom", "dateNaissance", "lieuNaissance",
                "nationalite", "sexe", "mention", "parcours", "anneeUniv"};
        for (String champ : obligatoires)
        {
            if (estVide(form.get(champ)))
            {
                return "Le champ " + champ + " est obligatoire.";
            }
        }
        if ("M1".equals(niveau) && estVide(form.get("licence")))
        {
            return "La licence obtenue est obligatoire en Master 1.";
        }
        if (!SEXES.contains(form.get("sexe")))
        {
            return "Le sexe doit etre Masculin ou Feminin.";
        }
        if (form.get("statutInscription") != null
                && !STATUTS.contains(form.get("statutInscription")))
        {
            return "Le statut est invalide.";
        }
        LocalDate date;
        try
        {
            date = LocalDate.parse(form.get("dateNaissance"));
        }
        catch (DateTimeParseException e)
        {
            return "La date de naissance doit etre au format AAAA-MM-JJ.";
        }
        if (date.isAfter(LocalDate.now()) || date.getYear() < 1900)
        {
            return "La date de naissance est incoherente.";
        }
        if (!form.get("anneeUniv").matches("\\d{4}-\\d{4}"))
        {
            return "L'annee universitaire doit etre au format AAAA-AAAA.";
        }
        if (!validerAnnee(form.get("anneeBacc")) || !validerAnnee(form.get("anneeLicence")))
        {
            return "Les annees doivent etre comprises entre 1950 et 2100.";
        }
        if (!longueurMax(form.get("nom"), 100) || !longueurMax(form.get("prenom"), 150)
                || !longueurMax(form.get("mention"), 100)
                || !longueurMax(form.get("parcours"), 150)
                || !longueurMax(form.get("cin"), 20)
                || !longueurMax(form.get("email"), 150)
                || !longueurMax(form.get("telephone"), 30)
                || !longueurMax(form.get("numeroBacc"), 50)
                || !longueurMax(form.get("licence"), 150))
        {
            return "Un champ depasse la longueur autorisee.";
        }
        return null;
    }

    private static boolean longueurMax(String valeur, int max)
    {
        return valeur == null || valeur.length() <= max;
    }

    private static boolean estVide(String valeur)
    {
        return valeur == null || valeur.isBlank();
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

    private static String decode(String valeur)
    {
        return valeur == null ? null : URLDecoder.decode(valeur, StandardCharsets.UTF_8);
    }

    private static String messageFlash(String code)
    {
        if ("ajoute".equals(code))
        {
            return "L'etudiant a ete ajoute.";
        }
        if ("supprime".equals(code))
        {
            return "L'etudiant a ete supprime.";
        }
        if ("modifie".equals(code))
        {
            return "L'etudiant a ete modifie.";
        }
        if ("exemples_charges".equals(code))
        {
            return "Les donnees d'exemple ont ete chargees.";
        }
        if ("reinitialise".equals(code))
        {
            return "Les donnees fictives ont ete supprimees.";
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
