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
import mg.scolarite.commun.service.EtudiantAdminService;

/**
 * Consultation et suppression des étudiants (inscription et réinscription).
 */
@WebServlet(name = "AdminEtudiantsServlet", urlPatterns = "/admin/etudiants")
public class AdminEtudiantsServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String VUE_LISTE = "/admin/etudiants.jsp";
    private static final String VUE_DETAIL = "/admin/etudiant-detail.jsp";
    private static final String MESSAGE_INDISPONIBLE =
            "Service indisponible. Vérifiez la configuration de la base.";

    private final EtudiantAdminService service = new EtudiantAdminService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        Administrateur connecte = administrateurConnecte(request);
        String source = sourceLecture(request.getParameter("source"), connecte);
        String niveau = niveau(request.getParameter("niveau"));
        String mention = request.getParameter("mention");
        String recherche = request.getParameter("recherche");

        request.setAttribute("source", source);
        request.setAttribute("niveau", niveau);
        request.setAttribute("mentionChoisie", mention);
        request.setAttribute("recherche", recherche);

        try
        {
            if ("detail".equals(request.getParameter("action")))
            {
                long id = lireId(request.getParameter("id"));
                if ("reinscription".equals(source))
                {
                    request.setAttribute("etudiant",
                            service.trouverEtudiantReinscription(connecte, id));
                }
                else
                {
                    request.setAttribute("etudiant",
                            service.trouverInscrit(connecte, niveau, id));
                }
                request.getRequestDispatcher(VUE_DETAIL).forward(request, response);
                return;
            }

            request.setAttribute("etudiants",
                    charger(connecte, source, niveau, mention, recherche));
            request.getRequestDispatcher(VUE_LISTE).forward(request, response);
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            afficherListeSecurisee(request, response, connecte, source, niveau,
                    mention, recherche);
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la lecture des étudiants", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
            afficherListeSecurisee(request, response, connecte, source, niveau,
                    mention, recherche);
        }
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
            if (!"supprimer".equals(action))
            {
                throw new IllegalArgumentException("Action inconnue.");
            }

            long id = lireId(request.getParameter("id"));
            String source = "reinscription".equals(request.getParameter("source"))
                    ? "reinscription" : "inscription";
            if ("reinscription".equals(source))
            {
                service.supprimerEtudiantReinscription(connecte, id);
                response.sendRedirect(request.getContextPath()
                        + "/admin/etudiants?source=reinscription&ok=1");
                return;
            }

            String niveau = niveau(request.getParameter("niveau"));
            service.supprimerInscrit(connecte, niveau, id);
            response.sendRedirect(request.getContextPath()
                    + "/admin/etudiants?source=inscription&niveau=" + niveau + "&ok=1");
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            doGet(request, response);
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la suppression d'un étudiant", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
            doGet(request, response);
        }
    }

    private List<?> charger(Administrateur connecte, String source, String niveau,
                            String mention, String recherche) throws SQLException
    {
        if ("reinscription".equals(source))
        {
            return service.listerEtudiantsReinscription(connecte, recherche);
        }
        return service.listerInscrits(connecte, niveau, mention, recherche);
    }

    private void afficherListeSecurisee(HttpServletRequest request, HttpServletResponse response,
                                         Administrateur connecte, String source, String niveau,
                                         String mention, String recherche)
            throws ServletException, IOException
    {
        request.setAttribute("source", source);
        request.setAttribute("etudiants", List.of());
        try
        {
            request.setAttribute("etudiants", charger(connecte, source, niveau, mention, recherche));
        }
        catch (IllegalArgumentException | SQLException e)
        {
            if (!"inscription".equals(source))
            {
                request.setAttribute("source", "inscription");
                try
                {
                    request.setAttribute("etudiants", charger(connecte, "inscription", niveau,
                            mention, recherche));
                }
                catch (IllegalArgumentException | SQLException ignore)
                {
                    request.setAttribute("etudiants", List.of());
                }
            }
        }
        request.getRequestDispatcher(VUE_LISTE).forward(request, response);
    }

    private static String sourceLecture(String source, Administrateur connecte)
    {
        if ("reinscription".equals(source) && connecte.isSuperAdmin())
        {
            return "reinscription";
        }
        return "inscription";
    }

    private static String niveau(String valeur)
    {
        return "M1".equals(valeur) ? "M1" : "L1";
    }

    private static long lireId(String valeur)
    {
        if (valeur == null || valeur.isBlank())
        {
            throw new IllegalArgumentException("Étudiant introuvable.");
        }
        try
        {
            return Long.parseLong(valeur.trim());
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException("Étudiant introuvable.");
        }
    }

    private Administrateur administrateurConnecte(HttpServletRequest request)
    {
        return (Administrateur) request.getSession()
                .getAttribute(AdminAuthFilter.SESSION_ADMIN);
    }
}
