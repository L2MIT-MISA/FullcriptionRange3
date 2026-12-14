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
import mg.scolarite.reinscription.service.ReinscriptionService;


@WebServlet(name = "ReinscriptionServlet", urlPatterns = "/reinscription")
public class ReinscriptionServlet extends HttpServlet {

    private static final String VUE = "/reinscription/matricule.jsp";

    private static final String SUITE = "/reinscription/ficheEtudiant";

    private final ReinscriptionService service = new ReinscriptionService();

    

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException 
    {
        afficher(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
        req.setCharacterEncoding("UTF-8");
        String saisie = req.getParameter("matricule");

        try 
        {
            Etudiant resultat = service.verifier(saisie);


            HttpSession session = req.getSession(true);  
            if (!session.isNew()) 
            {
                req.changeSessionId();
            }
            session.setAttribute("matricule", resultat.getMatricule());
            session.setAttribute("etudiant", resultat);

            session.setMaxInactiveInterval(30 * 60); // 30 minutes

            resp.sendRedirect(req.getContextPath() + SUITE);
        } 
        catch (ReinscriptionException e) 
        {
            if (e.getCause() != null) 
            {
                log("Erreur lors de la vérification du matricule", e.getCause());
            }
            req.setAttribute("erreur", e.getMessage());
            req.setAttribute("saisie", echapper(service.normaliser(saisie)));
            afficher(req, resp);
        }
    }

    private void afficher(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException 
    {
        recupererErreurDossier(req); //raha ts valider ny dossier de miverina amty page ty sy manapotra message d'erreur
        req.setAttribute("anneeResultat", ReinscriptionService.ANNEE_RESULTAT);
        req.getRequestDispatcher(VUE).forward(req, resp);
    }

    private static void recupererErreurDossier(HttpServletRequest req)//mamaky ny erreur stocker ao amle attribut en session nalefanle ValidationDossierServlet
    {
        String message;
        HttpSession session = req.getSession(false);
        if(session==null)
        {
            message =null;
        }
        else
        {
            message=(String)session.getAttribute("erreurDossier");
        }
        if (message != null)
        {
            session.removeAttribute("erreurDossier");
            if(req.getAttribute("erreur") == null)
            {
                req.setAttribute("erreur", message);
            }
        }
    }

    private static String echapper(String s) 
    {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}


