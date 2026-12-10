package mg.scolarite.inscription.admin.service;

import mg.scolarite.inscription.admin.dao.EtudiantL1DAOImpl;
import mg.scolarite.inscription.admin.dao.EtudiantM1DAOImpl;
import mg.scolarite.inscription.admin.dao.IEtudiantL1DAO;
import mg.scolarite.inscription.admin.dao.IEtudiantM1DAO;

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
                    IEtudiantL1DAO dao = new EtudiantL1DAOImpl();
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
                    IEtudiantM1DAO dao = new EtudiantM1DAOImpl();
                    inscritM1Service = new InscritM1Service(dao);
                }
            }
        }
        return inscritM1Service;
    }
}
