package admin.dao;

import admin.config.DatabaseConnection;
import admin.model.Etudiant;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EtudiantM1DAOImplTest {

    private Connection connection;
    private EtudiantM1DAOImpl dao;

    @BeforeEach
    void setUp() throws SQLException {
        connection = DatabaseConnection.getConnection();
        connection.setAutoCommit(false); // Isole chaque test dans une transaction
        dao = new EtudiantM1DAOImpl(connection);
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.rollback(); // Annule les insertions du test
            connection.setAutoCommit(true);
        }
    }

    @Test
    void testAjouterEtRecupererEtudiantM1() throws SQLException {
        Etudiant nouveau = new Etudiant();
        try {
            nouveau.setNom("TEST_NOM");
            nouveau.setPrenom("TestPrenom");
            nouveau.setDateNaissance(LocalDate.of(2003, 3, 20));
            nouveau.setLieuNaissance("Antananarivo");
            nouveau.setNationalite("Malagasy");

            nouveau.setSexe("Masculin");
            nouveau.setMention("Informatique");
            nouveau.setParcours("IA et Data");
            nouveau.setAnneeUniv("2026-2027");
            nouveau.setAdresse("Lot II A");
            nouveau.setCin("101999888777");
            nouveau.setTelephone("0321122233");
            nouveau.setNumeroBacc("BAC999");
            nouveau.setAnneeBacc((short) 2021);
            nouveau.setLicence("Licence Informatique");
            nouveau.setAnneeLicence((short) 2025);
        } catch (Exception e) {
            fail("Erreur lors de l'initialisation de l'étudiant : " + e.getMessage());
        }

        dao.ajouterEtudiant(nouveau); // ou ajouterEdutiant selon le nom conservé

        List<Etudiant> parMention = dao.getAllEtudiantByMention("Informatique");
        assertFalse(parMention.isEmpty());

        boolean trouve = parMention.stream().anyMatch(e ->
                "TEST_NOM".equals(e.getNom()) &&
                e.getNumeroInscription() != null &&
                e.getNumeroInscription().endsWith("-2027M1")
        );
        assertTrue(trouve, "L'étudiant inséré doit avoir un numéro généré au format UAOxxxx-2027M1");
    }

    @Test
    void testGetAllEtudiantByParcours() throws SQLException {
        List<Etudiant> resultats = dao.getAllEtudiantByParcours("Informatique", "ParcoursInexistant");
        assertNotNull(resultats);
        assertTrue(resultats.isEmpty());
    }
}