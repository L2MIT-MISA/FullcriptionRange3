package mg.scolarite.preinscription.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import mg.scolarite.commun.util.ConnexionBD;
import mg.scolarite.preinscription.modele.Formation;

public class FormationDao {
    public List<Formation> listerActives() throws SQLException {
        String sql = "SELECT id, etablissement, mention, parcours, niveau, serie_bac_compatible, active "
                   + "FROM formation WHERE active = TRUE AND niveau = 'L1' ORDER BY mention, parcours";
        List<Formation> liste = new ArrayList<>();
        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                liste.add(new Formation(rs.getLong("id"), rs.getString("etablissement"),
                        rs.getString("mention"), rs.getString("parcours"), rs.getString("niveau"),
                        rs.getString("serie_bac_compatible"), rs.getBoolean("active")));
            }
        }
        return liste;
    }
}