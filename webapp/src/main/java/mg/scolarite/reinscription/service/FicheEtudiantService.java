package mg.scolarite.reinscription.service;

import mg.scolarite.reinscription.modele.Etudiant;

// Service pour gérer les opérations liées à la fiche d'un étudiant.
public class FicheEtudiantService
{
    public void prepareFicheEtudiant( Etudiant etudiant )
    {
        // Incrémente l'année universitaire de l'étudiant pour la réinscription
        String[] anneeParts = etudiant.getAnnee().split( "-" );
        etudiant.setAnnee( (Integer.parseInt( anneeParts[0] ) + 1) + "-" + (Integer.parseInt( anneeParts[1] ) + 1 ) );

    }

    public void updateEtudiant( Etudiant etudiant )
    {
        // À voir avec les fonctionnalités futures liées à l'admin
    }
}