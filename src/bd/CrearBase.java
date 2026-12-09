/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bd;
import bd.Conexion;
import java.sql.*;
/**
 *
 * @author abeta
 */
public class CrearBase extends Conexion {
    Connection c;
    public CrearBase(){
        bd = "";
        c = conectar();
    }
    
    public void CrearBD(){
        PreparedStatement ps = null;
        String sql;
        
            
        
        try {
            sql = "CREATE DATABASE IF NOT EXISTS apuestaseml;";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "USE apuestaseml;";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE usuario ("
 + "codigo INT AUTO_INCREMENT PRIMARY KEY,"
 + "nombre VARCHAR(50) NOT NULL,"
 + "apellidos VARCHAR(50) NOT NULL,"
 + "usuario VARCHAR(30) NOT NULL UNIQUE,"
 + "contrasena VARCHAR(50) NOT NULL);";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE premio_peso ("
 + "cifras INT PRIMARY KEY,"
 + "premio DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(5,2) NOT NULL);";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "INSERT INTO premio_peso (cifras, premio, impuesto) VALUES (4, 5000, 10), (3, 2500, 5);";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE venta ("
 + "factura INT AUTO_INCREMENT PRIMARY KEY,"
 + "fecha DATE NOT NULL,"
 + "hora TIME NOT NULL,"
 + "cliente VARCHAR(100) NOT NULL,"
 + "codigo_usuario INT NOT NULL,"
 + "subtotal DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(12,2) NOT NULL,"
 + "total DECIMAL(12,2) NOT NULL,"
 + "FOREIGN KEY (codigo_usuario) REFERENCES usuario(codigo));";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE detalle_venta ("
 + "id INT AUTO_INCREMENT PRIMARY KEY,"
 + "factura INT NOT NULL,"
 + "numero VARCHAR(4) NOT NULL,"
 + "valor DECIMAL(12,2) NOT NULL,"
 + "impuesto DECIMAL(12,2) NOT NULL,"
 + "FOREIGN KEY (factura) REFERENCES venta(factura) ON DELETE CASCADE);";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            sql = "CREATE TABLE premio_mayor ("
 + "fecha DATE PRIMARY KEY,"
 + "numero CHAR(4) NOT NULL);";
            ps = c.prepareStatement(sql);
            ps.executeUpdate();

            System.out.println("Todo joya mi rey");
        }catch(Exception e) {
            System.out.println("Error"+e);
        }
        
    }
    
}
