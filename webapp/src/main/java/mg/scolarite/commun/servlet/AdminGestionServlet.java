package mg.scolarite.commun.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.service.AdministrateurService;

/**
 * Gestion des comptes administrateurs, réservée au super administrateur.
 */
@WebServlet(name = "AdminGestionServlet", urlPatterns = "/admin/admins")
public class AdminGestionServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    private final AdministrateurService service = new AdministrateurService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        afficher(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        try
        {
            if ("creer".equals(action))
            {
                creer(request);
            }
            else if ("activer".equals(action))
            {
                changerActif(request, true);
            }
            else if ("desactiver".equals(action))
            {
                changerActif(request, false);
            }
            else if ("reinitialiser".equals(action))
            {
                reinitialiser(request);
            }
            else
            {
                throw new IllegalArgumentException("Action inconnue.");
            }

            response.sendRedirect(request.getContextPath() + "/admin/admins?ok=1");
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            afficher(request, response);
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la gestion des administrateurs", e);
            request.setAttribute("erreur", AdminServletSupport.MESSAGE_INDISPONIBLE);
            afficher(request, response);
        }
    }

    private void creer(HttpServletRequest request) throws SQLException
    {
        service.creer(
                request.getParameter("identifiant"),
                request.getParameter("motDePasse"),
                request.getParameter("nom"),
                request.getParameter("mention"),
                request.getParameter("superAdmin") != null);
    }

    private void changerActif(HttpServletRequest request, boolean actif) throws SQLException
    {
        Administrateur connecte = AdminServletSupport.connecte(request);
        service.changerActif(lireId(request), actif, connecte.getId());
    }

    private void reinitialiser(HttpServletRequest request) throws SQLException
    {
        service.reinitialiserMotDePasse(lireId(request), request.getParameter("motDePasse"));
    }

    private void afficher(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        try
        {
            request.setAttribute("administrateurs", service.lister());
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la lecture des administrateurs", e);
            request.setAttribute("erreur", AdminServletSupport.MESSAGE_INDISPONIBLE);
            request.setAttribute("administrateurs", List.of());
        }

        request.getRequestDispatcher("/admin/admins.jsp").forward(request, response);
    }

    private long lireId(HttpServletRequest request)
    {
        String id = request.getParameter("id");
        if (id == null || id.isBlank())
        {
            throw new IllegalArgumentException("Administrateur introuvable.");
        }

        try
        {
            return Long.parseLong(id);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("Administrateur introuvable.");
        }
    }
}
