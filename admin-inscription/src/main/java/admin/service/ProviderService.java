package admin.service;

import admin.dao.IEtudiantL1DAO;
import admin.dao.IEtudiantM1DAO;
import admin.dao.EtudiantL1DAOImpl;
import admin.dao.EtudiantM1DAOImpl;

public class ProviderService {

    private static InscritL1Service inscritL1Service ;
    private static InscritM1Service inscritM1Service ;

    public static InscritM1Service getInscritM1Service() 
    {

        if(inscritM1Service == null) 
        {

            try
            {
                IEtudiantM1DAO dao = new EtudiantM1DAOImpl();
                inscritM1Service = new InscritM1Service(dao);
            }
            catch (Exception e)
            {
                throw new RuntimeException("Erreur lors de l'initialisation du service InscritM1Service : " + e.getMessage(), e);
            }

        }

        return inscritM1Service;
    }

    public static InscritL1Service getInscritL1Service() 
    {

        if(inscritL1Service == null) 
        {
            try
            {
                IEtudiantL1DAO dao = new EtudiantL1DAOImpl();
                inscritL1Service = new InscritL1Service(dao);
            }
            catch (Exception e)
            {
                throw new RuntimeException("Erreur lors de l'initialisation du service InscritL1Service : " + e.getMessage(), e);
            }

        }

        return inscritL1Service;
    }
}