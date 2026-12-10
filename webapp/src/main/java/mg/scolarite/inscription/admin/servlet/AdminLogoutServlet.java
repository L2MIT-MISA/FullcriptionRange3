package mg.scolarite.inscription.admin.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "AdminLogoutServlet", urlPatterns = "/admin/logout")
public class AdminLogoutServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    
    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        
        jakarta.servlet.http.HttpSession session = requete.getSession(false);
        if (session != null)
        {
            
            session.invalidate();
        }
        reponse.sendRedirect(requete.getContextPath() + "/admin/login");
    }
}
