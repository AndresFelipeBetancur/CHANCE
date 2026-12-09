
package bd;

import java.sql.*;

public class Conexion {

    String servidor="localhost", usuario="CUENTA_AUTORIZADA",
           contraseña="CONTRASEÑA", bd="", puerto="3306";

    Connection c;

    public Conexion(){

        CrearBD();
    }

    public Connection conectar(){

        String url="jdbc:mysql://"+servidor+":"+puerto+"/"+bd;
        Connection con = null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            con= DriverManager.getConnection(url,usuario,contraseña);
            System.out.println("Conectado con MySQL");
        }
        catch(Exception e)
        {
            System.out.println("Error: "+e);
        }

        return con;
    }

    public void CrearBD(){

        PreparedStatement ps = null;

        try {

            c = conectar();

            String sql = "CREATE USER IF NOT EXISTS 'apuestasu'@'localhost' IDENTIFIED BY 'apuestas123'";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE DATABASE IF NOT EXISTS apuestaseml";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX ON apuestaseml.* TO 'apuestasu'@'localhost'";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "FLUSH PRIVILEGES";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            ps.close();
            c.close();

            usuario = "apuestasu";
            contraseña = "apuestas123";
            bd = "apuestaseml";

            c = conectar();

            sql = "CREATE TABLE IF NOT EXISTS usuario ("
 + "codigo INT AUTO_INCREMENT PRIMARY KEY,"
 + "nombre VARCHAR(50) NOT NULL,"
 + "apellidos VARCHAR(50) NOT NULL,"
 + "usuario VARCHAR(30) NOT NULL UNIQUE,"
 + "contrasena VARCHAR(50) NOT NULL)";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE IF NOT EXISTS premio_peso ("
 + "cifras INT PRIMARY KEY,"
 + "premio DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(5,2) NOT NULL)";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "INSERT IGNORE INTO premio_peso (cifras, premio, impuesto) VALUES (4, 5000, 10), (3, 2500, 5)";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE IF NOT EXISTS venta ("
 + "factura INT AUTO_INCREMENT PRIMARY KEY,"
 + "fecha DATE NOT NULL,"
 + "hora TIME NOT NULL,"
 + "cliente VARCHAR(100) NOT NULL,"
 + "codigo_usuario INT NOT NULL,"
 + "subtotal DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(12,2) NOT NULL,"
 + "total DECIMAL(12,2) NOT NULL,"
 + "FOREIGN KEY (codigo_usuario) REFERENCES usuario(codigo))";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE IF NOT EXISTS detalle_venta ("
 + "id INT AUTO_INCREMENT PRIMARY KEY,"
 + "factura INT NOT NULL,"
 + "numero VARCHAR(4) NOT NULL,"
 + "valor DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(12,2) NOT NULL,"
 + "FOREIGN KEY (factura) REFERENCES venta(factura) ON DELETE CASCADE)";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE IF NOT EXISTS premio_mayor ("
 + "fecha DATE PRIMARY KEY,"
 + "numero CHAR(4) NOT NULL)";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            System.out.println("Todo joya");

        }
        catch(Exception e) {
            System.out.println("Error: "+e);
        }

    }
}
