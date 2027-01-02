
package mg.scolarite.reinscription.service;

import java.sql.SQLException;
import java.util.List;

import mg.scolarite.reinscription.dao.ReinscriptionDao;
import mg.scolarite.reinscription.modele.Etudiant;
import mg.scolarite.reinscription.modele.Reinscription;

// Confirme la réinscription d'un étudiant dont le dossier est validé :
// contrôle la décision du jury, calcule le niveau, enregistre (le numéro est généré par la base).
public class ConfirmationService
{
    public static final List<String> NIVEAUX = List.of("L1", "L2", "L3", "M1", "M2");

    private final ReinscriptionService verification;
    private final ReinscriptionDao dao;

    public ConfirmationService()
    {
        this(new ReinscriptionService(), new ReinscriptionDao(), new ReferenceBancaireDAO());
    }

    public ConfirmationService(ReinscriptionService verification, ReinscriptionDao dao)
    {
        this.verification = verification;
        this.dao = dao;
    }

    // ADMIS : niveau suivant. REDOUBLANT : même niveau. Toute autre décision, un niveau inconnu
    // ou un ADMIS de M2 (diplômé) est refusé.
    public static String niveauCible(String niveauActuel, String decision) throws ReinscriptionException
    {
        String niveau;
        int rang;

        niveau = niveauActuel == null ? "" : niveauActuel.trim().toUpperCase();
        rang = NIVEAUX.indexOf(niveau);
        if (rang < 0)
        {
            throw new ReinscriptionException("Niveau actuel inconnu pour cet étudiant.");
        }
        if ("REDOUBLANT".equalsIgnoreCase(decision == null ? "" : decision.trim()))
        {
            return(niveau);
        }
        if (!"ADMIS".equalsIgnoreCase(decision == null ? "" : decision.trim()))
        {
            throw new ReinscriptionException("Le jury n'autorise pas la réinscription pour ce numéro. Contactez la scolarité.");
        }
        if (rang == NIVEAUX.size() - 1)
        {
            throw new ReinscriptionException("Cursus terminé : aucune réinscription possible après le M2.");
        }
        return(NIVEAUX.get(rang + 1));
    }

    // Un second appel pour le même étudiant et la même année renvoie la réinscription
    // déjà enregistrée, sans rien modifier.
    public Reinscription confirmer(Etudiant etudiant) throws ReinscriptionException
    {
        Etudiant resultat;
        String niveau;

        if (etudiant == null || etudiant.getMatricule() == null)
        {
            throw new ReinscriptionException("Aucun étudiant à réinscrire.");
        }
        resultat = verification.verifier(etudiant.getMatricule());
        niveau = niveauCible(resultat.getNiveau(), resultat.getDecision());
        try
        {
            return(dao.enregistrer(resultat.getMatricule(), ReinscriptionService.ANNEE_REINSCRIPTION, niveau));
        }
        catch (SQLException e)
        {
            throw new ReinscriptionException("Service momentanément indisponible. Réessayez dans quelques instants.", e);
        }
    }
}
