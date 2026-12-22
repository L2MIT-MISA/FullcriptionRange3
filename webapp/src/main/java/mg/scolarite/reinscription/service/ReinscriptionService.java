package mg.scolarite.reinscription.service;

import java.sql.SQLException;
import java.util.Optional;
import java.util.regex.Pattern;

import mg.scolarite.reinscription.dao.EtudiantDao;
import mg.scolarite.reinscription.modele.Etudiant;


public class ReinscriptionService 
{


    public static final String ANNEE_RESULTAT = "2025-2026";

    public static final String ANNEE_REINSCRIPTION = "2025-2026";


    private static final String ADMIS = "ADMIS";
    private static final String REDOUBLANT = "REDOUBLANT";

    private static final Pattern FORMAT_MATRICULE = Pattern.compile("^[A-Z0-9]{6,30}$");

    private final EtudiantDao dao = new EtudiantDao();


    public String normaliser(String saisie) 
    {
        return saisie == null ? "" : saisie.replaceAll("\\s+", "").toUpperCase();
    }


    public Etudiant verifier(String saisie) throws ReinscriptionException 
    {
        String matricule = normaliser(saisie);

        if (matricule.isEmpty()) 
        {
            throw new ReinscriptionException("Saisissez votre numéro d'inscription.");
        }
        if (!FORMAT_MATRICULE.matcher(matricule).matches()) 
        {
            throw new ReinscriptionException("Numéro invalide : utilisez uniquement des lettres et des chiffres (6 à 30 caractères).");
        }

        Optional<Etudiant> resultat;
        try 
        {
            resultat = dao.search(matricule);
        } 
        catch (SQLException e) 
        {
            throw new ReinscriptionException("Service momentanément indisponible. Réessayez dans quelques instants.", e);
        }

        if (resultat.isEmpty()) 
        {
            throw new ReinscriptionException("Aucun résultat " + ANNEE_RESULTAT + " pour ce numéro. Vérifiez votre saisie.");
        }
        Etudiant etudiant = resultat.get();
        if (!ANNEE_RESULTAT.equals(etudiant.getAnnee())) 
        {
            throw new ReinscriptionException("Aucun résultat " + ANNEE_RESULTAT + " pour ce numéro. Vérifiez votre saisie.");
        }
        String decision = etudiant.getDecision();
        if (decision == null || (!ADMIS.equalsIgnoreCase(decision.trim()) && !REDOUBLANT.equalsIgnoreCase(decision.trim())))
        {
            throw new ReinscriptionException("Le jury n'autorise pas la réinscription pour ce numéro. Contactez la scolarité.");
        }
        return etudiant;
    }
}
