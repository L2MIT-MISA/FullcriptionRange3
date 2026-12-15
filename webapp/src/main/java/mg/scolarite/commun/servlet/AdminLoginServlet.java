package mg.scolarite.commun.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.commun.filtre.AdminAuthFilter;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.service.AdministrateurService;

/**
 * Connexion des administrateurs.
 */
@WebServlet(name = "AdminLoginServlet", urlPatterns = "/admin/login")
public class AdminLoginServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String MESSAGE_ERREUR = "Identifiant ou mot de passe incorrect.";

    private final AdministrateurService service = new AdministrateurService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute(AdminAuthFilter.SESSION_ADMIN) != null)
        {
            Administrateur administrateur =
                    (Administrateur) session.getAttribute(AdminAuthFilter.SESSION_ADMIN);
            response.sendRedirect(request.getContextPath() + pageAccueil(administrateur));
            return;
        }

        request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        String identifiant = request.getParameter("identifiant");
        String motDePasse = request.getParameter("motDePasse");

        try
        {
            Optional<Administrateur> trouve = service.authentifier(identifiant, motDePasse);
            if (trouve.isEmpty())
            {
                request.setAttribute("erreur", MESSAGE_ERREUR);
                request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
                return;
            }

            Administrateur administrateur = trouve.get();
            administrateur.setMotDePasseHash(null);

            HttpSession ancienne = request.getSession(false);
            if (ancienne != null)
            {
                ancienne.invalidate();
            }

            HttpSession session = request.getSession(true);
            session.setAttribute(AdminAuthFilter.SESSION_ADMIN, administrateur);

            response.sendRedirect(request.getContextPath() + pageAccueil(administrateur));
        }
        catch (SQLException | IllegalStateException e)
        {
            getServletContext().log("Echec de la connexion administrateur", e);
            request.setAttribute("erreur", "Service indisponible. Vérifiez la configuration de la base.");
            request.getRequestDispatcher("/admin/login.jsp").forward(request, response);
        }
    }

    private String pageAccueil(Administrateur administrateur)
    {
        if (administrateur.isSuperAdmin())
        {
            return "/admin/admins";
        }
        return "/admin/liste-admis";
    }
}
