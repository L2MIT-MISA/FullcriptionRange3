package mg.scolarite.reinscription.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.service.ConfirmationService;
import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.service.ValidationDossierService;

// Étape « dépôt du dossier ». GET : contrôle l'éligibilité puis affiche le formulaire.
// POST : réception du dossier (à implémenter : pièces, référence bancaire, puis session
// "validation" = TRUE et redirection vers /reinscription/confirmation).
@WebServlet("/reinscription/validation")
public class ValidationDossierServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    private static final String VUE = "/reinscription/getDocument.jsp";
    private static final String PAGE_DEBUT = "/reinscription";
    private static final String PAGE_VALIDATION = "/reinscription/validation";
    private static final String ATTRIBUT_ETUDIANT = "etudiant";
    private static final String ATTRIBUT_ERREUR = "erreurDossier";
    private static final String MESSAGE_SESSION_EXPIREE = "Votre session a expiré. Identifiez-vous de nouveau.";
    private static final String MESSAGE_DEPOT_INDISPONIBLE = "L'envoi du dossier n'est pas encore disponible.";

    private final ValidationDossierService service = new ValidationDossierService();

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session;
        Object enSession;
        Etudiant etudiant;
        String niveauCible;

        session = requete.getSession(false);
        enSession = session == null ? null : session.getAttribute(ATTRIBUT_ETUDIANT);
        if (!(enSession instanceof Etudiant))
        {
            refuser(requete, reponse, MESSAGE_SESSION_EXPIREE);
            return;
        }
        try
        {
            etudiant = service.verifierEligibilite(((Etudiant) enSession).getMatricule());
            niveauCible = ConfirmationService.niveauCible(etudiant.getNiveau(), etudiant.getDecision());
        }
        catch (ReinscriptionException e)
        {
            if (e.getCause() != null)
            {
                log("Erreur lors des contrôles d'éligibilité du dossier", e.getCause());
            }
            refuser(requete, reponse, e.getMessage());
            return;
        }
        requete.setAttribute(ATTRIBUT_ETUDIANT, etudiant);
        requete.setAttribute("niveauCible", niveauCible);
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        requete.getSession(true).setAttribute(ATTRIBUT_ERREUR, MESSAGE_DEPOT_INDISPONIBLE);
        reponse.sendRedirect(requete.getContextPath() + PAGE_VALIDATION);
    }

    private void refuser(HttpServletRequest requete, HttpServletResponse reponse, String message) throws IOException
    {
        requete.getSession(true).setAttribute(ATTRIBUT_ERREUR, message);
        reponse.sendRedirect(requete.getContextPath() + PAGE_DEBUT);
    }
}
