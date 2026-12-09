package admin.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class EtudiantTest {

    @Test
    void testCreationEtudiantM1AvecConstructeurEtGetters() {
        LocalDate dateNaissance = LocalDate.of(2002, 5, 14);
        Short anneeBacc = 2020;
        Short anneeLicence = 2024;

        Etudiant etudiant = new Etudiant(
                1,
                "UAO0001-2027M1",
                "RAKOTO",
                "Jean",
                dateNaissance,
                null,
                null,
                "Masculin",
                "M1",
                "Informatique",
                "Génie Logiciel",
                "2026-2027",
                "Antananarivo",
                "101234567890",
                "jean.rakoto@example.com",
                "0340000000",
                "BACC12345",
                anneeBacc,
                "Inscrit",
                "Licence Pro Informatique",
                anneeLicence
        );

        assertEquals(1, etudiant.getId());
        assertEquals("UAO0001-2027M1", etudiant.getNumeroInscription());
        assertEquals("RAKOTO", etudiant.getNom());
        assertEquals("M1", etudiant.getNiveau());
        assertEquals(Short.valueOf((short) 2024), etudiant.getAnneeLicence());
        assertEquals("jean.rakoto@example.com", etudiant.getEmail());
    }

    @Test
    void testSettersEtudiant() throws Exception {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("RASOA");
        etudiant.setPrenom("Marie");
        etudiant.setSexe("Feminin");
        etudiant.setNiveau("M1");
        etudiant.setMention("Mathématiques");
        etudiant.setParcours("Statistiques");
        etudiant.setAnneeUniv("2026-2027");
        etudiant.setLicence("Licence Mathématiques");
        etudiant.setAnneeLicence((short) 2025);

        assertAll(
                () -> assertEquals("RASOA", etudiant.getNom()),
                () -> assertEquals("Marie", etudiant.getPrenom()),
                () -> assertEquals("Feminin", etudiant.getSexe()),
                () -> assertEquals("M1", etudiant.getNiveau()),
                () -> assertEquals("Licence Mathématiques", etudiant.getLicence()),
                () -> assertEquals((short) 2025, etudiant.getAnneeLicence())
        );
    }
}