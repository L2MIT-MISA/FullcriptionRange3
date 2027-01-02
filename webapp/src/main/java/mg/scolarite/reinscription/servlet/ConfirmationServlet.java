package mg.scolarite.reinscription.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Reinscription;
import mg.scolarite.reinscription.service.ConfirmationService;
import mg.scolarite.reinscription.service.ReinscriptionException;

// Dernière page du parcours. Contrat avec la validation du dossier (session) :
//   "etudiant"   : instance de Etudiant (matricule et niveau actuel renseignés)
//   "validation" : Boolean.TRUE quand le dossier est validé
// Sans ces deux attributs, retour au dépôt du dossier. L'opération est idempotente.
@WebServlet(name = "ConfirmationServlet", urlPatterns = "/reinscription/confirmation")
public class ConfirmationServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    private static final String VUE = "/reinscription/confirmation.jsp";
    private static final String DEPOT_DOSSIER = "/reinscription/getDocument.jsp";
    private static final String ATTRIBUT_ETUDIANT = "etudiant";
    private static final String ATTRIBUT_VALIDATION = "validation";

    private final ConfirmationService service = new ConfirmationService();

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session;
        Object etudiant;
        Object validation;
        Reinscription reinscription;

        session = requete.getSession(false);
        etudiant = session == null ? null : session.getAttribute(ATTRIBUT_ETUDIANT);
        validation = session == null ? null : session.getAttribute(ATTRIBUT_VALIDATION);
        
        if (!(etudiant instanceof Etudiant) || !Boolean.TRUE.equals(validation))
        {
            reponse.sendRedirect(requete.getContextPath() + DEPOT_DOSSIER);
            return;
        }
        try
        {
            reinscription = service.confirmer((Etudiant) etudiant);
            requete.setAttribute("reinscription", reinscription);
        }
        catch (ReinscriptionException e)
        {
            if (e.getCause() != null)
            {
                log("Erreur lors de la confirmation de la réinscription", e.getCause());
            }
            requete.setAttribute("erreur", e.getMessage());
        }
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }
}
