package mg.scolarite.commun.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "AdminLogoutServlet", urlPatterns = "/admin/logout")
public class AdminLogoutServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse)
            throws ServletException, IOException
    {
        HttpSession session = requete.getSession(false);
        String attendu = session == null ? null : (String) session.getAttribute("csrf");
        if (attendu == null || !attendu.equals(requete.getParameter("csrf")))
        {
            reponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Jeton CSRF invalide.");
            return;
        }
        session.invalidate();
        reponse.sendRedirect(requete.getContextPath() + "/admin/login");
    }
}
