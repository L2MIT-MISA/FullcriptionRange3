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

import mg.scolarite.commun.util.JetonCsrf;

/**
 * Vérifie le jeton CSRF de chaque POST vers {@code /admin/*} et fournit le
 * jeton courant aux pages JSP via l'attribut de requête {@code csrf}.
 */
@WebFilter(filterName = "AdminCsrfFilter", urlPatterns = "/admin/*")
public class AdminCsrfFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException
    {
        HttpServletRequest requete = (HttpServletRequest) request;
        HttpServletResponse reponse = (HttpServletResponse) response;

        HttpSession session = requete.getSession(true);
        String jeton = (String) session.getAttribute(JetonCsrf.NOM);
        if (jeton == null)
        {
            jeton = JetonCsrf.generer();
            session.setAttribute(JetonCsrf.NOM, jeton);
        }
        requete.setAttribute(JetonCsrf.NOM, jeton);

        if ("POST".equalsIgnoreCase(requete.getMethod())
                && !JetonCsrf.estValide(jeton, requete.getParameter(JetonCsrf.NOM)))
        {
            reponse.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Jeton CSRF manquant ou invalide. Rechargez la page et recommencez.");
            return;
        }

        chain.doFilter(request, response);
    }
}