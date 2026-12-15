package mg.scolarite.commun.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Optional;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import mg.scolarite.commun.modele.AnneeUniversitaire;
import mg.scolarite.commun.service.CampagneService;

/**
 * Paramètres de la campagne de préinscription (date et heure limites).
 */
@WebServlet(name = "AdminParametresServlet", urlPatterns = "/admin/parametres")
public class AdminParametresServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;
    private static final String VUE = "/admin/parametres.jsp";
    private static final String MESSAGE_INDISPONIBLE =
            "Service indisponible. Vérifiez la configuration de la base.";
    private static final DateTimeFormatter FORMAT_SAISIE =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private static final DateTimeFormatter FORMAT_AFFICHAGE =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final CampagneService service = new CampagneService();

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
        try
        {
            service.definirDateLimite(lireDate(request.getParameter("dateLimite")));
            response.sendRedirect(request.getContextPath() + "/admin/parametres?ok=1");
        }
        catch (IllegalArgumentException e)
        {
            request.setAttribute("erreur", e.getMessage());
            afficher(request, response);
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de l'enregistrement de la date limite", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
            afficher(request, response);
        }
    }

    private void afficher(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
    {
        try
        {
            Optional<AnneeUniversitaire> annee = service.anneeActive();
            if (annee.isEmpty())
            {
                if (request.getAttribute("erreur") == null)
                {
                    request.setAttribute("erreur", "Aucune année universitaire active.");
                }
            }
            else
            {
                request.setAttribute("annee", annee.get());
                OffsetDateTime limite = annee.get().getDateLimitePreinscription();
                if (limite != null)
                {
                    ZonedDateTime local = limite.atZoneSameInstant(ZoneId.systemDefault());
                    request.setAttribute("dateLimiteValeur", local.format(FORMAT_SAISIE));
                    request.setAttribute("dateLimiteAffichage", local.format(FORMAT_AFFICHAGE));
                }
            }
        }
        catch (SQLException e)
        {
            getServletContext().log("Echec de la lecture de l'année active", e);
            request.setAttribute("erreur", MESSAGE_INDISPONIBLE);
        }

        request.getRequestDispatcher(VUE).forward(request, response);
    }

    private static OffsetDateTime lireDate(String valeur)
    {
        if (valeur == null || valeur.isBlank())
        {
            return null;
        }
        try
        {
            LocalDateTime locale = LocalDateTime.parse(valeur.trim());
            return locale.atZone(ZoneId.systemDefault()).toOffsetDateTime();
        }
        catch (DateTimeParseException e)
        {
            throw new IllegalArgumentException("Date et heure invalides.");
        }
    }
}
