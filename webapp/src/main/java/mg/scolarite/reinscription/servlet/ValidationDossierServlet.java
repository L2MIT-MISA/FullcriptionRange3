package mg.scolarite.reinscription.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Parcours;
import mg.scolarite.reinscription.service.ConfirmationService;
import mg.scolarite.reinscription.service.DossierInvalideException;
import mg.scolarite.reinscription.service.DossierRecu;
import mg.scolarite.reinscription.service.FichierRecu;


import mg.scolarite.reinscription.service.ReinscriptionException;
import mg.scolarite.reinscription.service.ValidationDossierService;

@MultipartConfig(
    fileSizeThreshold = 1024*1024,
    maxFileSize = 5L*1024*1024,
    maxRequestSize = 12L*1024*1024
)
@WebServlet("/reinscription/validation")

public class ValidationDossierServlet extends HttpServlet
{
    private long serialVersionUID = 1L;
    private String VUE = "/reinscription/getDocument.jsp";
    private String PAGE_CONFIRMATION= "/reinscription/confirmation";
    private String PAGE_VALIDATION = "/reinscription/validation";
    private String PAGE_DEBUT = "/reinscription";
    private String MESSAGE_SESSION_EXPIREE = "Votre session a expiré. Identifiez-vous de nouveau.";
    private String MESSAGE_TROP_GROS = "Fichier trop volumineux (5 Mo maximum par fichier).";
    private String MESSAGE_ILLISIBLE = "Votre dossier n'a pas pu être lu. Renvoyez-le.";
    private String MESSAGE_DEPOT_INDISPONIBLE = "L'envoi du dossier n'est pas encore disponible.";
    private String ATTRIBUT_ETUDIANT = "etudiant";
    private String ATTRIBUT_ERREUR = "erreurDossier";
    private long TAILLE_MAX = 5 * 1024 * 1024;
    private ValidationDossierService service = new ValidationDossierService();


    protected void doGet(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        String niveauCible;
        HttpSession session;
        Etudiant etudiant;

        session = requete.getSession(false);
        if(session==null)
        {
            refuser(requete, reponse, MESSAGE_SESSION_EXPIREE);
            return;
        }
        else
        {
            etudiant=(Etudiant)session.getAttribute(ATTRIBUT_ETUDIANT);
        }

        try
        {
            etudiant = service.verifierEligibilite(etudiant.getMatricule());
            niveauCible = ConfirmationService.niveauCible(etudiant.getNiveau(), etudiant.getDecision());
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
        requete.setAttribute("niveauCible", niveauCible);
        requete.getRequestDispatcher(VUE).forward(requete, reponse);
    }

    protected void doPost(HttpServletRequest requete, HttpServletResponse reponse) throws ServletException, IOException
    {
        HttpSession session = requete.getSession(false);
        Etudiant etudiant = null;
        String parcours, referenceBancaire;
        Part pieceIdentite, photoIdentite;
        if(session !=null)
        {
            etudiant = (Etudiant)session.getAttribute(ATTRIBUT_ETUDIANT);
        }
        else
        {
            refuser(requete, reponse, MESSAGE_SESSION_EXPIREE);
            return;
        }
        
        if(etudiant == null)
        {
            refuser(requete, reponse, MESSAGE_SESSION_EXPIREE);
            return;
        }
        try
        {
            requete.getParts();
            parcours= requete.getParameter("parcours");
            referenceBancaire = requete.getParameter("referenceBancaire");
            pieceIdentite = requete.getPart("pieceIdentite");
            photoIdentite = requete.getPart("photoIdentite");
        }
        catch(IllegalStateException e)
        {
            retourFormulaire(requete, reponse, MESSAGE_TROP_GROS);
            return;
        }
        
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

    private void retourFormulaire(HttpServletRequest requete, HttpServletResponse reponse, String message) throws IOException
    {
        requete.getSession(false).setAttribute(ATTRIBUT_ERREUR, message);
        reponse.sendRedirect(requete.getContextPath() + PAGE_VALIDATION);
    }

}