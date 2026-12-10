package bd;

import java.sql.*;
import gui.*;

public class Conexion {

    String servidor="localhost", usuario="apuestasu",
           contraseña="apuestas123", bd="", puerto="3306";
    
    String nombreBD;
    
    Connection c;

    public Conexion(){

    }

    public String getNombreBD() {
        return nombreBD;
    }
    
    public Connection conectarServidor(){

        String url="jdbc:mysql://"+servidor+":"+puerto+"/";
        Connection con = null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            con= DriverManager.getConnection(url,usuario,contraseña);
            
        }
        catch(Exception e)
        {
            System.out.println("Error: "+e);
        }

        return con;
    }

    public Connection conectar(String nombre){
        bd = nombre;
        String url="jdbc:mysql://"+servidor+":"+puerto+"/"+bd;
        Connection con = null;

        try{
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            con= DriverManager.getConnection(url,usuario,contraseña);
            System.out.println("Conectado con la base de datos");
        }
        catch(Exception e)
        {
            System.out.println("Error: "+e);
        }

        return con;
    }

    public void CrearBD(String nombre){
        bd = nombre;
        PreparedStatement ps = null;
        
        
        try {

            c = conectarServidor();

            String sql = "CREATE DATABASE "+bd;
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            c.close();

            c = conectar(bd);

            sql = "CREATE TABLE IF NOT EXISTS usuario ("
 + "codigo INT AUTO_INCREMENT PRIMARY KEY,"
 + "nombre VARCHAR(50) NOT NULL,"
 + "apellidos VARCHAR(50) NOT NULL,"
 + "usuario VARCHAR(30) NOT NULL,"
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

            

        }
        catch(SQLException e) {
            if (e.getErrorCode() == 1007) {
                Informacion in = new Informacion(null,true,"La base de datos ya esta creada");
                in.setSize(300,200);
                in.setVisible(true);
                
                
                
            } else {
                System.out.println("Error: "+e);
            }
            
        }

    }
}