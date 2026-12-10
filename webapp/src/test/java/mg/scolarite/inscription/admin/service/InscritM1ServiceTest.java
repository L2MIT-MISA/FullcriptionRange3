package mg.scolarite.inscription.admin.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.Test;

import mg.scolarite.inscription.admin.dao.IEtudiantM1DAO;
import mg.scolarite.inscription.admin.modele.Etudiant;

class InscritM1ServiceTest
{
    private final IEtudiantM1DAO dao = mock(IEtudiantM1DAO.class);
    private final InscritM1Service service = new InscritM1Service(dao);

    
    @Test
    void getAllInscritsDelegueAuDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        when(dao.getAllEtudiant()).thenReturn(List.of(etudiant));

        assertEquals(List.of(etudiant), service.getAllInscrits());
        verify(dao).getAllEtudiant();
    }

    
    @Test
    void getInscritByParcoursUtiliseMentionEtParcours() throws Exception
    {
        when(dao.getAllEtudiantByParcours("Informatique", "IA et Data"))
                .thenReturn(List.of(new Etudiant(), new Etudiant()));

        assertEquals(2, service.getInscritByParcours("Informatique", "IA et Data").size());
    }

    
    @Test
    void sqlExceptionConvertieEnInscritException() throws Exception
    {
        when(dao.getMentions()).thenThrow(new SQLException("base indisponible"));

        assertThrows(InscritException.class, () -> service.getMentions());
    }

    
    @Test
    void ajouterInscritAppelleLeDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("TEST");

        service.ajouterInscrit(etudiant);

        verify(dao).ajouterEtudiant(etudiant);
    }

    
    @Test
    void lectureParIdentifiant() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        when(dao.getEtudiantById(9)).thenReturn(etudiant);

        assertTrue(etudiant == service.getInscritById(9));
    }
}
