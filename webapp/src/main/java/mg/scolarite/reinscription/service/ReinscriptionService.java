package mg.scolarite.reinscription.service;

import mg.scolarite.reinscription.dao.ResultatAnnuelDao;
import mg.scolarite.reinscription.modele.ResultatAnnuel;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;


public class ReinscriptionService {


    public static final String ANNEE_RESULTAT = "2025-2026";

    public static final String ANNEE_REINSCRIPTION = "2025-2026";


    private static final Set<String> DECISIONS_AUTORISEES =
            Set.of(ResultatAnnuel.ADMIS, ResultatAnnuel.REDOUBLANT);

    private static final Pattern FORMAT_MATRICULE = Pattern.compile("^[A-Z0-9]{6,30}$");

    private final ResultatAnnuelDao dao = new ResultatAnnuelDao();


    public String normaliser(String saisie) {
        return saisie == null ? "" : saisie.replaceAll("\\s+", "").toUpperCase();
    }


    public ResultatAnnuel verifier(String saisie) throws ReinscriptionException {
        String matricule = normaliser(saisie);

        if (matricule.isEmpty()) {
            throw new ReinscriptionException("Saisissez votre numéro d'inscription.");
        }
        if (!FORMAT_MATRICULE.matcher(matricule).matches()) {
            throw new ReinscriptionException(
                    "Numéro invalide : utilisez uniquement des lettres et des chiffres (6 à 30 caractères).");
        }

        Optional<ResultatAnnuel> resultat;
        try {
            resultat = dao.trouverParMatriculeEtAnnee(matricule, ANNEE_RESULTAT);
        } catch (SQLException e) {
            throw new ReinscriptionException(
                    "Service momentanément indisponible. Réessayez dans quelques instants.", e);
        }

        if (resultat.isEmpty()) {
            throw new ReinscriptionException(
                    "Aucun résultat " + ANNEE_RESULTAT + " pour ce numéro. Vérifiez votre saisie.");
        }
        if (!DECISIONS_AUTORISEES.contains(resultat.get().getDecision())) {
            throw new ReinscriptionException(
                    "Le jury n'autorise pas la réinscription pour ce numéro. Contactez la scolarité.");
        }
        return resultat.get();
    }
}
