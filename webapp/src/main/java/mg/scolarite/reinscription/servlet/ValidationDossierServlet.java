package mg.scolarite.reinscription.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.service.ValidationDossierService;

@WebServlet("/reinscription/validation")

public class ValidationDossierServlet extends HttpServlet
{
    private long serialVersionUID = 1L;
    private String VUE = "/reinscription/getDocument.jsp";
    private String PAGE_DEBUT = "/reinscription";
    private String ATTRIBUT_MATRICULE = "matricule";
    private String ATTRIBUT_ERREUR = "erreurDossier";
    private ValidationDossierService service = new ValidationDossierService();


    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session;
        String matricule;
        Etudiant etudiant;

        session = requete.getSession(false);
        if(session==null)
        {
            matricule=null;
        }
        else
        {
            matricule=(String)session.getAttribute(ATTRIBUT_MATRICULE);
        }

        try
        {
            etudiant = service.verifierEligibilite(matricule);
        }
        catch (ReinscriptionException e)
        {
            if(e.getCause() != null)
            {
                log("Erreur lors des contrôles d'éligibilité du dossier", e.getCause());
            }
            refuser(requete, reponse, e.getMessage());
            return;
        }
        requete.setAttribute("etudiant", etudiant);
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }

    private void refuser(HttpServletRequest requete, HttpServletResponse reponse, String message) throws IOException
    {
        requete.getSession(true).setAttribute(ATTRIBUT_ERREUR, message);
        reponse.sendRedirect(requete.getContextPath() + PAGE_DEBUT);
    }
}