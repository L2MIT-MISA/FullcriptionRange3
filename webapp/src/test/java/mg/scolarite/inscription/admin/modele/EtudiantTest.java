package mg.scolarite.inscription.admin.modele;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class EtudiantTest
{
    
    @Test
    void constructeurInitialiseTousLesChamps()
    {
        Etudiant etudiant = new Etudiant(1, "UAO0001-2027L1", "RAKOTO", "Jean",
                LocalDate.of(2007, 8, 12), "Toamasina", "Malagasy", "Masculin",
                "L1", "Informatique", "Developpement Web", "2026-2027",
                "Lot IV B", "201012345678", "jean@example.com", "0341122334",
                "BACC2026-001", (short) 2026, "Inscrit", null, null);

        assertEquals(1, etudiant.getId());
        assertEquals("UAO0001-2027L1", etudiant.getNumeroInscription());
        assertEquals("Inscrit", etudiant.getStatutInscription());
        assertEquals("jean@example.com", etudiant.getEmail());
        assertNull(etudiant.getLicence());
    }

    
    @Test
    void settersEtGettersSontCoherents()
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("RASOA");
        etudiant.setEmail("rasoa@example.com");
        etudiant.setStatutInscription("En attente");
        etudiant.setAnneeLicence((short) 2025);

        assertEquals("RASOA", etudiant.getNom());
        assertEquals("rasoa@example.com", etudiant.getEmail());
        assertEquals("En attente", etudiant.getStatutInscription());
        assertEquals(Short.valueOf((short) 2025), etudiant.getAnneeLicence());
    }
}
