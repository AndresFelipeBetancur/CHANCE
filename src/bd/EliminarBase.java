package bd;

import java.sql.*;

public class EliminarBase extends Conexion {

    public EliminarBase() {
        c = conectarServidor();
    }

    public void EliminarBD() {
        String sql = "DROP DATABASE IF EXISTS apuestaseml";
        PreparedStatement ps = null;
        try {
            ps = c.prepareCall(sql);
            ps.executeUpdate();
            c.close();
        }
        catch(Exception e) {
            System.out.println("Error: "+e);
        }
    }

}