package mg.scolarite.reinscription.service;

import java.sql.SQLException;
import java.util.Optional;

import mg.scolarite.reinscription.dao.EtudiantDao;
import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Etudiant;

public class ValidationDossierService
{
    String MESSAGE_SESSION_EXPIREE = "Votre session a expiré. Identifiez-vous de nouveau.";
    String MESSAGE_ETUDIANT_INTROUVABLE = "Dossier étudiant introuvable. Contactez la scolarité.";
    String MESSAGE_INDISPONIBLE = "Service momentanément indisponible. Réessayez dans quelques instants.";
    private String dernierMessageErreur;
    private ReinscriptionService verification;
    private ReinscriptionDao reinscriptions;

    public ValidationDossierService()
    {
        this(new ReinscriptionService(), new ReinscriptionDao(), new EtudiantDao());
    }

    public ValidationDossierService(ReinscriptionService verification, ReinscriptionDao reinscriptions, EtudiantDao etudiants)
    {
        this.verification = verification;
        this.reinscriptions = reinscriptions;
    }
    
    public String getDernierMessageErreur()
    {
        return(dernierMessageErreur);
    }

    // Vérifie que l'étudiant peut déposer un dossier et renvoie sa fiche rechargée depuis la base.
    // Ordre : on s'arrête à la première cause de refus.
    public Etudiant verifierEligibilite(String matricule) throws ReinscriptionException
    {
        String normalise;
        Etudiant etudiant;

        if (matricule == null || matricule.isBlank())
        {
            throw new ReinscriptionException(MESSAGE_SESSION_EXPIREE);
        }
        normalise = verification.normaliser(matricule);

        // Décision du jury : ADMIS ou REDOUBLANT.
        etudiant=verification.verifier(normalise);
        if(etudiant==null)
        {
            throw new ReinscriptionException(MESSAGE_ETUDIANT_INTROUVABLE);
        }

        try
        {
            if(reinscriptions.trouver(normalise, ReinscriptionService.ANNEE_REINSCRIPTION).isPresent())
            {
                throw new ReinscriptionException("Vous êtes déjà réinscrit(e) pour l'année "+ ReinscriptionService.ANNEE_REINSCRIPTION + ".");
            }
        }
        catch(SQLException e)
        {
            throw new ReinscriptionException(MESSAGE_INDISPONIBLE, e);
        }
        return(etudiant);
    }
    
    public Boolean validerDossier(Etudiant etudiant, String parcours, Part pieceIdentite, Part photoIdentite, String referenceBancaire)
    {

    }
}
