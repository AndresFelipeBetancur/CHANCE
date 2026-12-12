package bd;

import gui.Informacion;
import java.sql.*;

public class EliminarBase extends Conexion {

    public EliminarBase() {
        c = conectarServidor();
    }

    public void EliminarBD(String nombre) {
        String sql = "DROP DATABASE "+nombre;
        PreparedStatement ps = null;
        
        try {
            ps = c.prepareCall(sql);
            ps.executeUpdate();
            c.close();
        }
        
        
        catch(SQLException e) {
            
            if (e.getErrorCode() == 1008) {
                
                Informacion in = new Informacion(null,true,"La base de datos ya esta eliminada");
                in.setSize(300,200);
                in.setVisible(true);
                
                
                
            } else {
                System.out.println("Error: "+e);
            }
            
        }
    }

}