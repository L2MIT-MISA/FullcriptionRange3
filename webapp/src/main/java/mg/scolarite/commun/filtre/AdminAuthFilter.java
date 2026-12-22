package mg.scolarite.commun.filtre;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.commun.modele.Administrateur;

/**
 * Portier des pages d'administration.
 */
@WebFilter(filterName = "AdminAuthFilter", urlPatterns = "/admin/*")
public class AdminAuthFilter implements Filter
{
    public static final String SESSION_ADMIN = "admin";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException
    {
        HttpServletRequest requete = (HttpServletRequest) request;
        HttpServletResponse reponse = (HttpServletResponse) response;
        String chemin = requete.getServletPath();

        if ("/admin/login".equals(chemin) || "/admin/logout".equals(chemin))
        {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = requete.getSession(false);
        if (session == null || session.getAttribute(SESSION_ADMIN) == null)
        {
            reponse.sendRedirect(requete.getContextPath() + "/admin/login");
            return;
        }

        if (chemin.startsWith("/admin/admins") || chemin.startsWith("/admin/parametres"))
        {
            Administrateur administrateur = (Administrateur) session.getAttribute(SESSION_ADMIN);
            if (!administrateur.isSuperAdmin())
            {
                reponse.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
        }

        reponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        reponse.setHeader("Pragma", "no-cache");
        chain.doFilter(request, response);
    }
}
