package mg.scolarite.reinscription.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import mg.scolarite.reinscription.modele.ResultatAnnuel;
import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.service.ReinscriptionService;


@WebServlet(name = "ReinscriptionServlet", urlPatterns = "/reinscription")
public class ReinscriptionServlet extends HttpServlet {

    private static final String VUE = "/reinscription/matricule.jsp";

    private static final String SUITE = "/reinscription/informations";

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
            ResultatAnnuel resultat = service.verifier(saisie);


            HttpSession session = req.getSession(true);
            if (!session.isNew()) 
            {
                req.changeSessionId();
            }
            session.setAttribute("matricule", resultat.getMatricule());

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
        req.setAttribute("anneeResultat", ReinscriptionService.ANNEE_RESULTAT);
        req.getRequestDispatcher(VUE).forward(req, resp);
    }


    private static String echapper(String s) 
    {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}


