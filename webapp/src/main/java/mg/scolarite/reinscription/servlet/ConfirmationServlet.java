package mg.scolarite.reinscription.servlet;

import java.io.IOException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Reinscription;
import mg.scolarite.reinscription.service.ConfirmationService;
import mg.scolarite.reinscription.service.ReinscriptionException;

// Dernière page du parcours : affiche la réinscription enregistrée (numéro, niveau, étudiant).
// Lecture seule : l'enregistrement est fait par ConfirmationService.enregistrer(),
// appelé à la fin de la validation du dossier.
@WebServlet(name = "ConfirmationServlet", urlPatterns = "/reinscription/confirmation")
public class ConfirmationServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    private static final String VUE = "/reinscription/confirmation.jsp";
    private static final String ATTRIBUT_MATRICULE = "matricule";

    private final ConfirmationService service = new ConfirmationService();

    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session;
        Object matricule;
        Optional<Reinscription> reinscription;

        session = requete.getSession(false);
        matricule = session == null ? null : session.getAttribute(ATTRIBUT_MATRICULE);
        if (matricule == null)
        {
            reponse.sendRedirect(requete.getContextPath() + "/reinscription");
            return;
        }
        try
        {
            reinscription = service.consulter(matricule.toString());
            if (reinscription.isPresent())
            {
                requete.setAttribute("reinscription", reinscription.get());
            }
            else
            {
                requete.setAttribute("erreur", "Aucune réinscription enregistrée pour ce matricule.");
            }
        }
        catch (ReinscriptionException e)
        {
            if (e.getCause() != null)
            {
                log("Erreur lors de la lecture de la réinscription", e.getCause());
            }
            requete.setAttribute("erreur", e.getMessage());
        }
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }
}
