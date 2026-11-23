package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import com.example.Object.Classe;
import com.example.Object.ConfigClass;
import com.example.Object.Type_batiment;
import com.example.Utils.connection;

public class ConfigClassDAO {
    public Vector getAllConfigClass() {
        Vector configClasses = new Vector();
        String sql = "select configClass.id_config_class, configClass.id_classe,configClass.id_type_batiment,configClass.surface_batie_min,configClass.surface_batie_max,classe.valeur,type_batiment.type\n"
                + //
                "from configClass\n" + //
                "join classe\n" + //
                "on classe.id_classe = configClass.id_classe\n" + //
                "join type_batiment\n" + //
                "on type_batiment.id_type = configClass.id_type_batiment";
        try (Connection c = connection.getconnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                ConfigClass config = new ConfigClass();
                Classe classe = new Classe();
                Type_batiment type_batiment = new Type_batiment();
                classe.setId_classe(rs.getString("id_classe"));
                classe.setNiveau(rs.getString("valeur"));
                type_batiment.setId_type_batiment(rs.getString("id_type_batiment"));
                type_batiment.setType_batiment(rs.getString("type"));
                config.setClasse(classe);
                config.setType_batiment(type_batiment);
                double max = rs.getDouble("surface_batie_max");
                config.setSurface_batie_max(rs.wasNull() ? null : max);
                config.setSurface_batie_min(rs.getDouble("surface_batie_min"));
                configClasses.add(config);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return configClasses;
    }
}
