package mg.scolarite.reinscription.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Reinscription;
import mg.scolarite.reinscription.modele.ResultatAnnuel;

// Enregistre la réinscription avec le numéro fourni par l'étape de validation du dossier.
// Tout est déjà défini en amont : ce service ne choisit ni numéro ni niveau.
public class ConfirmationService
{
    public static final List<String> NIVEAUX = List.of("L1", "L2", "L3", "M1", "M2");

    // Même format que les autres phases : UAO + compteur (4 chiffres min.) + - + année + niveau.
    private static final Pattern FORMAT_NUMERO = Pattern.compile("^UAO\\d{4,}-\\d{4}(L[1-3]|M[1-2])$");

    private final ReinscriptionService verification;
    private final ReinscriptionDao dao;

    public ConfirmationService()
    {
        this(new ReinscriptionService(), new ReinscriptionDao());
    }

    public ConfirmationService(ReinscriptionService verification, ReinscriptionDao dao)
    {
        this.verification = verification;
        this.dao = dao;
    }

    // Réinscription enregistrée pour l'année en cours, s'il y en a une.
    public Optional<Reinscription> consulter(String matricule) throws ReinscriptionException
    {
        try
        {
            return(dao.trouver(verification.normaliser(matricule), ReinscriptionService.ANNEE_REINSCRIPTION));
        }
        catch (SQLException e)
        {
            throw new ReinscriptionException("Service momentanément indisponible. Réessayez dans quelques instants.", e);
        }
    }

    // Appelé à la fin de la validation du dossier. Un second appel pour le même étudiant
    // et la même année renvoie la réinscription déjà enregistrée, sans rien modifier.
    public Reinscription enregistrer(String matricule, String numeroInscription, String niveau) throws ReinscriptionException
    {
        String numero;
        String niveauNormalise;
        ResultatAnnuel resultat;

        numero = numeroInscription == null ? "" : numeroInscription.trim().toUpperCase();
        niveauNormalise = niveau == null ? "" : niveau.trim().toUpperCase();
        if (!FORMAT_NUMERO.matcher(numero).matches())
        {
            throw new ReinscriptionException("Numéro d'inscription invalide.");
        }
        if (!NIVEAUX.contains(niveauNormalise) || !numero.endsWith(niveauNormalise))
        {
            throw new ReinscriptionException("Niveau incohérent avec le numéro d'inscription.");
        }
        resultat = verification.verifier(matricule);
        try
        {
            return(dao.enregistrer(resultat.getMatricule(), ReinscriptionService.ANNEE_REINSCRIPTION, niveauNormalise, numero));
        }
        catch (SQLException e)
        {
            throw new ReinscriptionException("Service momentanément indisponible. Réessayez dans quelques instants.", e);
        }
    }
}
