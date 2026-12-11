package mg.scolarite.inscription.service;
import mg.scolarite.inscription.dao.EtudiantL1DaoImpl;
import mg.scolarite.inscription.dao.EtudiantM1DaoImpl;
import mg.scolarite.inscription.dao.EtudiantL1Dao;
import mg.scolarite.inscription.dao.EtudiantM1Dao;

public final class ProviderService
{
    
    private static volatile InscritL1Service inscritL1Service;
    
    private static volatile InscritM1Service inscritM1Service;

    
    private ProviderService()
    {
    }

    
    public static InscritL1Service getInscritL1Service()
    {
        
        if (inscritL1Service == null)
        {
            synchronized (ProviderService.class)
            {
                
                
                if (inscritL1Service == null)
                {
                    EtudiantL1Dao dao = new EtudiantL1DaoImpl();
                    inscritL1Service = new InscritL1Service(dao);
                }
            }
        }
        return inscritL1Service;
    }

    
    public static InscritM1Service getInscritM1Service()
    {
        if (inscritM1Service == null)
        {
            synchronized (ProviderService.class)
            {
                if (inscritM1Service == null)
                {
                    EtudiantM1Dao dao = new EtudiantM1DaoImpl();
                    inscritM1Service = new InscritM1Service(dao);
                }
            }
        }
        return inscritM1Service;
    }
}
