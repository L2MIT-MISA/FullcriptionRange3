package mg.scolarite.inscription.admin.servlet;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.inscription.admin.config.Configuration;
import mg.scolarite.inscription.admin.filtre.AdminAuthFilter;
import mg.scolarite.inscription.admin.util.MotDePasse;

@WebServlet(name = "AdminLoginServlet", urlPatterns = "/admin/login")
public class AdminLoginServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    
    private static final String VUE = "/admin/login.jsp";
    
    private static final String MESSAGE_ERREUR =
            "Identifiant ou mot de passe incorrect, ou configuration manquante.";

    
    @Override
    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        HttpSession session = requete.getSession(true);
        
        
        if (session.getAttribute(AdminAuthFilter.SESSION_ADMIN) != null)
        {
            reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits");
            return;
        }
        
        
        requete.setAttribute("csrf", jeton(session));
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }

    
    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        requete.setCharacterEncoding("UTF-8");
        HttpSession session = requete.getSession(true);
        String jetonAttendu = (String) session.getAttribute("csrf");
        String jetonRecu = requete.getParameter("csrf");

        
        
        if (jetonAttendu == null || !jetonAttendu.equals(jetonRecu))
        {
            reponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Jeton CSRF invalide.");
            return;
        }

        String identifiant = requete.getParameter("identifiant");
        String motDePasse = requete.getParameter("motDePasse");
        
        
        String identifiantAttendu = Configuration.get("admin.identifiant", "admin");
        String hash = Configuration.get("admin.mot_de_passe_hash", null);

        if (hash == null || identifiant == null
                || !identifiant.trim().equals(identifiantAttendu)
                || !MotDePasse.verifier(motDePasse, hash))
        {
            
            
            requete.setAttribute("erreur", MESSAGE_ERREUR);
            requete.setAttribute("csrf", jeton(session));
            requete.getRequestDispatcher(VUE).forward(requete, reponse);
            return;
        }

        
        
        session.invalidate();
        HttpSession nouvelle = requete.getSession(true);
        nouvelle.setAttribute(AdminAuthFilter.SESSION_ADMIN, identifiantAttendu);
        nouvelle.setAttribute("csrf", UUID.randomUUID().toString());
        reponse.sendRedirect(requete.getContextPath() + "/admin/inscrits");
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
