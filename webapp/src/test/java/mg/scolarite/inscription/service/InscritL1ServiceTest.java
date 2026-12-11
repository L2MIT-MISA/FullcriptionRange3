package mg.scolarite.inscription.service;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.Test;

import mg.scolarite.inscription.dao.EtudiantL1Dao;
import mg.scolarite.inscription.modele.Etudiant;

class InscritL1ServiceTest
{
    private final EtudiantL1Dao dao = mock(EtudiantL1Dao.class);
    private final InscritL1Service service = new InscritL1Service(dao);

    
    @Test
    void getAllInscritsDelegueAuDao() throws Exception
    {
        Etudiant etudiant = new Etudiant();
        when(dao.getAllEtudiant()).thenReturn(List.of(etudiant));

        assertEquals(List.of(etudiant), service.getAllInscrits());
        verify(dao).getAllEtudiant();
    }

    
    @Test
    void filtrageParMentionEtParcours() throws Exception
    {
        when(dao.getAllEtudiantByMention("Informatique")).thenReturn(List.of(new Etudiant()));
        when(dao.getAllEtudiantByParcours("Informatique", "Dev Web")).thenReturn(List.of());

        assertEquals(1, service.getInscritByMention("Informatique").size());
        assertTrue(service.getInscritByParcours("Informatique", "Dev Web").isEmpty());
    }

    
    @Test
    void sqlExceptionConvertieEnInscritException() throws Exception
    {
        when(dao.getAllEtudiant()).thenThrow(new SQLException("base indisponible"));

        assertThrows(InscritException.class, () -> service.getAllInscrits());
    }

    
    @Test
    void ajouterInscritRefuseNull()
    {
        assertThrows(IllegalArgumentException.class, () -> service.ajouterInscrit(null));
    }

    
    @Test
    void suppressionDelegueeAuDao() throws Exception
    {
        when(dao.supprimerEtudiant(5)).thenReturn(true);

        assertTrue(service.supprimerInscrit(5));
        verify(dao).supprimerEtudiant(5);
    }
}
