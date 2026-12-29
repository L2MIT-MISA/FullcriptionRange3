package mg.scolarite.reinscription.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import mg.scolarite.reinscription.modele.Etudiant;

import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.service.ValidationDossierService;

@MultipartConfig(
    fileSizeThreshold = 1024*1024,
    maxFileSize = 10*1024*1024,
    maxRequestSize = 30*1024*1024
)
@WebServlet("/reinscription/validation")

public class ValidationDossierServlet extends HttpServlet
{
    private long serialVersionUID = 1L;
    private String VUE = "/reinscription/getDocument.jsp";
    private String PAGE_CONFIRMATION= "/reinscription/confirmation";
    private String PAGE_DEBUT = "/reinscription";
    private String ATTRIBUT_ETUDIANT = "etudiant";
    private String ATTRIBUT_ERREUR = "erreurDossier";
    private long TAILLE_MAX = 5 * 1024 * 1024;
    private ValidationDossierService service = new ValidationDossierService();


    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session;
        Etudiant etudiant;

        session = requete.getSession(false);
        if(session==null)
        {
            matricule=null;
        }
        else
        {
            etudiant=(etudiant)session.getAttribute(ATTRIBUT_ETUDIANT);
        }

        try
        {
            etudiant = service.verifierEligibilite(etudiant.getMatricule());
        }
        catch (ReinscriptionException e)
        {
            if(e.getCause() != null)
            {
                log("Erreur lors des contrôles d'éligibilité du dossier", e.getCause());
            }
            refuser(requete, reponse, e.getMessage());
            return;
        }
        requete.setAttribute(ATTRIBUT_ETUDIANT, etudiant);
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }

    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session = requete.getSession(false);
        Etudiant etudiant = null;
        String parcours, referenceBancaire;
        Part pieceIdentite, photoIdentite;
        if( session !=null)
        {
            etudiant = (Etudiant)session.getAttribute(ATTRIBUT_ETUDIANT);
        }
        
        if(etudiant == null)
        {
            reponse.sendRedirect(requete.getContextPath() + PAGE_DEBUT);
        }
        parcours= requete.getParameter("parcours");
        referenceBancaire = requete.getParameter("referenceBancaire");
        pieceIdentite = requete.getPart("pieceIdentite");
        photoIdentite = requete.getPart("photoIdentite");
        DossierValidationResult resultat = service.validerDossier(etudiant, parcours, pieceIdentite, photoIdentite, referenceBancaire);


        if (resultat.estValide())
        {
            Path tempDir = Files.createTempDirectory("reinscription-");
            session.setAttribute(ATTRIBUT_ETUDIANT, etudiant);
            session.setAttribute(ATTRIBUT_VALIDATION, Boolean.TRUE);
            reponse.sendRedirect(requete.getContextPath() + PAGE_CONFIRMATION);
        }
        else
        {
            session.setAttribute(ATTRIBUT_ERREUR, resultat.getPremiereErreur());
            reponse.sendRedirect(requete.getContextPath() + PAGE_VALIDATION);
        }

    }

    private void refuser(HttpServletRequest requete, HttpServletResponse reponse, String message) throws IOException
    {
        requete.getSession(true).setAttribute(ATTRIBUT_ERREUR, message);
        reponse.sendRedirect(requete.getContextPath() + PAGE_DEBUT);
    }
}