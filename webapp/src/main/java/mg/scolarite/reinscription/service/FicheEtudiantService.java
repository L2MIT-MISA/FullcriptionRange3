package mg.scolarite.reinscription.service;

import mg.scolarite.reinscription.modele.Etudiant;

// Service pour gérer les opérations liées à la fiche d'un étudiant.
public class FicheEtudiantService
{
    // "2025-2026" devient "2026-2027". Un libellé invalide est renvoyé tel quel.
    // Ne modifie jamais l'étudiant : appeler cette méthode plusieurs fois donne le même résultat.
    public String anneeSuivante(String annee)
    {
        String[] parties;

        if (annee == null)
        {
            return("");
        }
        parties = annee.split("-");
        if (parties.length != 2)
        {
            return(annee);
        }
        try
        {
            return((Integer.parseInt(parties[0].trim()) + 1) + "-" + (Integer.parseInt(parties[1].trim()) + 1));
        }
        catch (NumberFormatException e)
        {
            return(annee);
        }
    }

    public void updateEtudiant(Etudiant etudiant)
    {
        // À voir avec les fonctionnalités futures liées à l'admin
    }
}
