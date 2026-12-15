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

    private final EtudiantAdminService service = new EtudiantAdminService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        Administrateur connecte = AdminServletSupport.connecte(request);
        String source = sourceLecture(request.getParameter("source"), connecte);
        String niveau = niveau(request.getParameter("niveau"));
        String mention = request.getParameter("mention");
        String recherche = request.getParameter("recherche");

        request.setAttribute("source", source);
        request.setAttribute("niveau", niveau);
        request.setAttribute("mentionChoisie", mention);
        request.setAttribute("recherche", recherche);

        if ("detail".equals(request.getParameter("action")))
        {
            try
            {
                long id = lireId(request.getParameter("id"));
                request.setAttribute("etudiant", "reinscription".equals(source)
                        ? service.trouverEtudiantReinscription(connecte, id)
                        : service.trouverInscrit(connecte, niveau, id));
                request.getRequestDispatcher(VUE_DETAIL).forward(request, response);
                return;
            }
            catch (IllegalArgumentException | SQLException e)
            {
                signaler(request, e, "Echec de la lecture d'un étudiant");
            }
        }

        afficherListe(request, response, connecte, source, niveau, mention, recherche);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        Administrateur connecte = AdminServletSupport.connecte(request);

        try
        {
            if (!"supprimer".equals(request.getParameter("action")))
            {
                throw new IllegalArgumentException("Action inconnue.");
            }

            long id = lireId(request.getParameter("id"));
            if ("reinscription".equals(request.getParameter("source")))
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
        catch (IllegalArgumentException | SQLException e)
        {
            signaler(request, e, "Echec de la suppression d'un étudiant");
            doGet(request, response);
        }
    }

    private void afficherListe(HttpServletRequest request, HttpServletResponse response,
                               Administrateur connecte, String source, String niveau,
                               String mention, String recherche)
            throws ServletException, IOException
    {
        try
        {
            Object etudiants = "reinscription".equals(source)
                    ? service.listerEtudiantsReinscription(connecte, recherche)
                    : service.listerInscrits(connecte, niveau, mention, recherche);
            request.setAttribute("etudiants", etudiants);
        }
        catch (IllegalArgumentException | SQLException e)
        {
            signaler(request, e, "Echec de la lecture des étudiants");
            request.setAttribute("etudiants", List.of());
        }
        request.getRequestDispatcher(VUE_LISTE).forward(request, response);
    }

    private void signaler(HttpServletRequest request, Exception erreur, String message)
    {
        if (erreur instanceof SQLException)
        {
            getServletContext().log(message, erreur);
            request.setAttribute("erreur", AdminServletSupport.MESSAGE_INDISPONIBLE);
        }
        else
        {
            request.setAttribute("erreur", erreur.getMessage());
        }
    }

    private static String sourceLecture(String source, Administrateur connecte)
    {
        return "reinscription".equals(source) && connecte.isSuperAdmin()
                ? "reinscription" : "inscription";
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
}
