package mg.scolarite.commun.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.scolarite.commun.filtre.AdminAuthFilter;
import mg.scolarite.commun.modele.Administrateur;
import mg.scolarite.commun.service.ListeAdmisService;

/**
 * Gestion de la liste des étudiants autorisés à l'inscription ({@code liste_admis}).
 */
@WebServlet(name = "AdminListeAdmisServlet", urlPatterns = "/admin/liste-admis")
public class AdminListeAdmisServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String VUE = "/admin/liste-admis.jsp";
    private static final String MESSAGE_INDISPONIBLE =
            "Service indisponible. Vérifiez la configuration de la base.";

    private final ListeAdmisService service = new ListeAdmisService();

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
        Administrateur connecte = administrateurConnecte(request);
        String action = request.getParameter("action");

        try
        {
            if ("ajouter".equals(action))
            {
                service.ajouter(connecte,
                        request.getParameter("numeroBacc"),
                        request.getParameter("niveau"),
                        request.getParameter("nom"),
                        request.getParameter("prenom"),
                        request.getParameter("mention"),
                        request.getParameter("parcours"),
                        request.getParameter("admis") != null);
            }
            else if ("supprimer".equals(action))
            {
                service.supprimer(connecte,
                        request.getParameter("numeroBacc"),
                        request.getParameter("niveau"),
                        request.getParameter("mention"),
                        request.getParameter("parcours"));
            }
            else if ("basculer".equals(action))
            {
                service.basculer(connecte,
                        request.getParameter("numeroBacc"),
                        request.getParameter("niveau"),
                        request.getParameter("mention"),
                        request.getParameter("parcours"));
            }
            else
            {
                throw new IllegalArgumentException("Action inconnue.");
            }

            response.sendRedirect(request.getContextPath() + "/admin/liste-admis?ok=1");
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            afficher(request, response);
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la gestion de la liste des admis", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
            afficher(request, response);
        }
    }

    private void afficher(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        Administrateur connecte = administrateurConnecte(request);
        boolean affichageListe = request.getParameter("action") == null;
        String niveau = affichageListe ? request.getParameter("niveau") : null;
        String mention = affichageListe ? request.getParameter("mention") : null;
        String parcours = affichageListe ? request.getParameter("parcours") : null;
        String recherche = affichageListe ? request.getParameter("recherche") : null;

        request.setAttribute("niveauChoisi", niveau);
        request.setAttribute("mentionChoisie", mention);
        request.setAttribute("parcoursChoisi", parcours);
        request.setAttribute("recherche", recherche);

        try
        {
            request.setAttribute("etudiants",
                    service.lister(connecte, niveau, mention, parcours, recherche));
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("etudiants", List.of());
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la lecture de la liste des admis", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
            request.setAttribute("etudiants", List.of());
        }

        request.getRequestDispatcher(VUE).forward(request, response);
    }

    private Administrateur administrateurConnecte(HttpServletRequest request)
    {
        return (Administrateur) request.getSession()
                .getAttribute(AdminAuthFilter.SESSION_ADMIN);
    }
}
