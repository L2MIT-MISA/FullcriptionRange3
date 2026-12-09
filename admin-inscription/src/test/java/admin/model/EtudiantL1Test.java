package admin.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class EtudiantL1Test {

    @Test
    void testCreationEtudiantL1AvecConstructeurEtGetters() {
        LocalDate dateNaissance = LocalDate.of(2007, 8, 12);
        Short anneeBacc = 2026;

        Etudiant etudiantL1 = new Etudiant(
                1,
                "UAO0001-2027L1",
                "RANDRIA",
                "Luc",
                dateNaissance,
                "Toamasina",
                "Malagasy",
                "Masculin",
                "L1",
                "Informatique",
                "Développement Web",
                "2026-2027",
                "Lot IV B",
                "201012345678",
                "luc.randria@example.com",
                "0341122334",
                "BACC2026-001",
                anneeBacc,
                "Inscrit",
                null,
                null
        );

        assertAll(
                () -> assertEquals(1, etudiantL1.getId()),
                () -> assertEquals("UAO0001-2027L1", etudiantL1.getNumeroInscription()),
                () -> assertEquals("RANDRIA", etudiantL1.getNom()),
                () -> assertEquals("Toamasina", etudiantL1.getLieuNaissance()),
                () -> assertEquals("Malagasy", etudiantL1.getNationalite()),
                () -> assertEquals("L1", etudiantL1.getNiveau()),
                () -> assertEquals(Short.valueOf((short) 2026), etudiantL1.getAnneeBacc()),
                () -> assertNull(etudiantL1.getLicence()),
                () -> assertNull(etudiantL1.getAnneeLicence())
        );
    }

    @Test
    void testSettersEtudiantL1() throws Exception {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("RAVAO");
        etudiant.setPrenom("Harena");
        etudiant.setDateNaissance(LocalDate.of(2008, 1, 25));
        etudiant.setLieuNaissance("Fianarantsoa");
        etudiant.setNationalite("Malagasy");
        etudiant.setSexe("Feminin");
        etudiant.setNiveau("L1");
        etudiant.setMention("Gestion");
        etudiant.setParcours("Comptabilité");
        etudiant.setAnneeUniv("2026-2027");
        etudiant.setNumeroBacc("BAC2026-88");
        etudiant.setAnneeBacc((short) 2026);

        assertAll(
                () -> assertEquals("RAVAO", etudiant.getNom()),
                () -> assertEquals("Fianarantsoa", etudiant.getLieuNaissance()),
                () -> assertEquals("Malagasy", etudiant.getNationalite()),
                () -> assertEquals("L1", etudiant.getNiveau()),
                () -> assertEquals((short) 2026, etudiant.getAnneeBacc())
        );
    }
}