package admin.dao;

import admin.config.DatabaseConnection;
import admin.model.Etudiant;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EtudiantL1DAOImplTest {

    private Connection connection;
    private EtudiantL1DAOImpl dao;

    @BeforeEach
    void setUp() throws SQLException {
        connection = DatabaseConnection.getConnection();
        connection.setAutoCommit(false); // Isole le test dans une transaction
        dao = new EtudiantL1DAOImpl();
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.rollback(); // Annule l'insertion après chaque test
            connection.setAutoCommit(true);
        }
    }

    @Test
    void testAjouterEtRecupererEtudiantL1() throws SQLException {
        Etudiant nouveauL1 = new Etudiant();
        try {
            nouveauL1.setNom("TEST_L1");
            nouveauL1.setPrenom("Koto");
            nouveauL1.setDateNaissance(LocalDate.of(2007, 11, 5));
            nouveauL1.setLieuNaissance("Antananarivo");
            nouveauL1.setNationalite("Malagasy");
            nouveauL1.setSexe("Masculin");
            nouveauL1.setMention("Informatique");
            nouveauL1.setParcours("Systèmes et Réseaux");
            nouveauL1.setAnneeUniv("2026-2027");
            nouveauL1.setAdresse("Analakely");
            nouveauL1.setCin("101000111222");
            nouveauL1.setTelephone("0331234567");
            nouveauL1.setNumeroBac("BAC2026-777");
            nouveauL1.setAnneeBac((short) 2026);
        } catch (Exception e) {
            fail("Erreur d'initialisation L1 : " + e.getMessage());
        }

        dao.ajouterEtudiant(nouveauL1); // ou ajouterEdutiant selon votre interface

        List<Etudiant> liste = dao.getAllEtudiantByMention("Informatique");
        assertFalse(liste.isEmpty());

        boolean trouve = liste.stream().anyMatch(e ->
                "TEST_L1".equals(e.getNom()) &&
                "Antananarivo".equals(e.getLieuNaissance()) &&
                "L1".equals(e.getNiveau()) &&
                e.getNumeroInscription() != null &&
                e.getNumeroInscription().endsWith("-2027L1")
        );
        assertTrue(trouve, "L'étudiant L1 doit être enregistré avec un numéro au format UAOxxxx-2027L1");
    }

    @Test
    void testGetAllEtudiantByParcoursL1() throws SQLException {
        List<Etudiant> resultats = dao.getAllEtudiantByParcours("Informatique", "ParcoursInexistant");
        assertNotNull(resultats);
        assertTrue(resultats.isEmpty());
    }
}