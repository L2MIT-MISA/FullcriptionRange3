package mg.scolarite.inscription.servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.inscription.config.Constantes;
import mg.scolarite.inscription.config.Messages;
import mg.scolarite.inscription.modele.Dossier;
import mg.scolarite.inscription.service.Services;
import mg.scolarite.inscription.util.Flash;

@WebServlet("/inscription/espace/paiement")

public class PaiementServlet extends HttpServlet
{
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest requete, HttpServletResponse response) throws ServletException, IOException
    {
        HttpSession session = requete.getSession(false);
        String action = requete.getParameter(Constantes.PARAM_ACTION);

        try
        {
            Dossier dossier = Contexte.dossier(requete);
            if(Constantes.ACTION_AJOUTER.equals(action))
            {
                Services.versements().ajouter(dossier,
                    requete.getParameter(Constantes.PARAM_REFERENCE),
                    requete.getParameter(Constantes.PARAM_MONTANT));
                Flash.ok(session, Messages.OK_VERSEMENT);
            }
            else if(Constantes.ACTION_SUPPRIMER.equals(action))
            {
                long id = Long.parseLong(requete.getParameter(Constantes.PARAM_ID));
                Services.versements().supprimer(dossier, id);
                Flash.ok(session, Messages.OK_SUPPRESSION_VERSEMENT);
            }
            else
            {
                throw new IllegalArgumentException(Messages.ERREUR_ACTION);
            }
        }
        catch(NumberFormatException e)
        {
            Flash.erreur(session, Messages.ERREUR_ACTION);
        }
        catch(IllegalArgumentException e)
        {
            Flash.erreur(session, e.getMessage());
        }
        catch(SQLException e)
        {
            getServletContext().log("Erreur SQL (paiement)", e);
            Flash.erreur(session, Messages.ERREUR_TECHNIQUE);
        }

        response.sendRedirect(Contexte.url(requete, Constantes.SECTION_PAIEMENT));
    }
}