package admin.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class EtudiantTest {

    @Test
    void testGetter() {
        LocalDate dateNaissance = LocalDate.of(2002, 5, 14);
        Short anneeBacc = 2020;
        Short anneeLicence = 2023;

        Etudiant etudiant = new Etudiant(
                1,
                "INS-2026-001",
                "Rakoto",
                "Toky",
                dateNaissance,
                "M",
                "M1",
                "Informatique",
                "Génie Logiciel",
                "2025-2026",
                "Antananarivo",
                "101234567890",
                "toky.rakoto@example.mg",
                "0341234567",
                "BAC-2020-999",
                anneeBacc,
                "VALIDE",
                "Licence Informatique",
                anneeLicence
        );

        assertEquals(1, etudiant.getId());
        assertEquals("INS-2026-001", etudiant.getNumeroInscription());
        assertEquals("Rakoto", etudiant.getNom());
        assertEquals("Toky", etudiant.getPrenom());
        assertEquals(LocalDate.of(2002, 5, 14), etudiant.getDateNaissance());
        assertEquals("M", etudiant.getSexe());
        assertEquals("M1", etudiant.getNiveau());
        assertEquals("Informatique", etudiant.getMention());
        assertEquals("Génie Logiciel", etudiant.getParcours());
        assertEquals("2025-2026", etudiant.getAnneeUniv());
        assertEquals("Antananarivo", etudiant.getAdresse());
        assertEquals("101234567890", etudiant.getCin());
        assertEquals("toky.rakoto@example.mg", etudiant.getEmail());
        assertEquals("0341234567", etudiant.getTelephone());
        assertEquals("BAC-2020-999", etudiant.getNumeroBacc());
        assertEquals((short) 2020, etudiant.getAnneeBacc());
        assertEquals("Licence Informatique", etudiant.getLicence());
        assertEquals((short) 2023, etudiant.getAnneeLicence());
    }

    @Test
    void testSetter() {
        Etudiant etudiant = new Etudiant();
        LocalDate naissance = LocalDate.of(2004, 11, 2);

        etudiant.setId(42);
        etudiant.setNumeroInscription("INS-2026-042");
        etudiant.setNom("Rabe");
        etudiant.setPrenom("Soa");
        etudiant.setDateNaissance(naissance);
        etudiant.setSexe("F");
        etudiant.setNiveau("L1");
        etudiant.setMention("Sciences");
        etudiant.setParcours("Maths-Info");
        etudiant.setAnneeUniv("2026-2027");
        etudiant.setAdresse("Toamasina");
        etudiant.setCin("301987654321");
        etudiant.setTelephone("0329876543");
        etudiant.setNumeroBac("BAC-2024-123");
        etudiant.setAnneeBac((short) 2024);
        etudiant.setStatusInscription("EN_ATTENTE");
        etudiant.setLicence("Aucune");
        etudiant.setAnneeLicence(null);

        assertEquals(42, etudiant.getId());
        assertEquals("INS-2026-042", etudiant.getNumeroInscription());
        assertEquals("Rabe", etudiant.getNom());
        assertEquals("Soa", etudiant.getPrenom());
        assertEquals(naissance, etudiant.getDateNaissance());
        assertEquals("F", etudiant.getSexe());
        assertEquals("L1", etudiant.getNiveau());
        assertEquals("Sciences", etudiant.getMention());
        assertEquals("Maths-Info", etudiant.getParcours());
        assertEquals("2026-2027", etudiant.getAnneeUniv());
        assertEquals("Toamasina", etudiant.getAdresse());
        assertEquals("301987654321", etudiant.getCin());
        assertEquals("0329876543", etudiant.getTelephone());
        assertEquals("BAC-2024-123", etudiant.getNumeroBacc());
        assertEquals((short) 2024, etudiant.getAnneeBacc());
        assertEquals("Aucune", etudiant.getLicence());
        assertNull(etudiant.getAnneeLicence());
    }
}