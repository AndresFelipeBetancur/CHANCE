/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bd;
import java.sql.*;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import premios.*;
import gui.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author abeta
 */

public class Premiobd extends Conexion {
    Connection c;
    

    public Premiobd(String nombre) {
        c = conectar(nombre);
    }
    
    public void guardarPremio(premios.Premio premio) {
        
        try {
            
            
            String sql = "SELECT * FROM premio_peso";
            PreparedStatement ps = null;
            
            ps = c.prepareCall(sql);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                
                sql = "UPDATE premio_peso SET premio=?, impuesto=? WHERE cifras=?";
                ps = null;
                
                ps = c.prepareCall(sql);
                ps.setDouble(1, premio.getNumero3());
                ps.setDouble(2, premio.getImpuesto3());
                ps.setInt(3, 3);
                
                ps.executeUpdate();
                
                
                ps = c.prepareCall(sql);
                
                ps.setInt(1, premio.getNumero4());
                ps.setDouble(2, premio.getImpuesto4());
                ps.setInt(3, 4);
                
                ps.executeUpdate();
                
            } else {
                
                sql = "INSERT INTO premio_peso(cifras,premio,impuesto) VALUES(?,?,?)";
                ps = null;
                
                ps = c.prepareCall(sql);
                ps.setInt(1, 3);
                ps.setDouble(2, premio.getNumero3());
                ps.setDouble(3, premio.getImpuesto3());
                
                ps.executeUpdate();
                
                
                ps = c.prepareCall(sql);
                
                ps.setInt(1, 4);
                ps.setInt(2, premio.getNumero4());
                ps.setDouble(3, premio.getImpuesto4());
                
                ps.executeUpdate();
                
            }
            
            c.close();
            
        } catch(Exception e) {
            System.out.println("Error "+e);
        }
        
    }
    
    public boolean guardarMayor(Ganadores ganador) {
        
        try {
            String sql = "INSERT INTO premio_mayor(fecha,numero) VALUES(?,?)";
            PreparedStatement ps = null;
            
            ps = c.prepareCall(sql);
            ps.setString(1, ganador.getFecha());
            ps.setString(2, ganador.getNumero());
            ps.executeUpdate();
            c.close();
            
            return true;
            
        } catch(Exception e) {
            System.out.println("Error "+e);
        }
        
        return false;
    }
    
    public boolean modificarMayor(Ganadores ganador) {
        
        try {
            String sql = "UPDATE premio_mayor SET numero=? WHERE fecha=?";
            PreparedStatement ps = null;
            
            ps = c.prepareCall(sql);
            ps.setString(1, ganador.getNumero());
            ps.setString(2, ganador.getFecha());
            int filas = ps.executeUpdate();
            c.close();
            
            return filas > 0;
            
        } catch(Exception e) {
            System.out.println("Error "+e);
        }
        
        return false;
    }
    
    public void buscarMayor(String inicio, String fin, JTextArea resultadoA) {
        
        try {
            String sql = "SELECT * FROM premio_mayor WHERE fecha BETWEEN ? AND ? ORDER BY fecha";
            PreparedStatement ps = null;
            
            ps = c.prepareCall(sql);
            ps.setString(1, inicio);
            ps.setString(2, fin);
            ResultSet rs = ps.executeQuery();
            
            resultadoA.setText("");
            boolean encontrado = false;
            
            while (rs.next()) {
                resultadoA.append("Fecha: " + rs.getString("fecha") + "\n");
                resultadoA.append("Numero ganador: " + rs.getString("numero") + "\n");
                encontrado = true;
            }
            
            if (!encontrado) {
                resultadoA.setText("No hay ganadores en ese rango de fechas.");
            }
            
            c.close();
            
        } catch(Exception e) {
            System.out.println("Error "+e);
        }
        
    }
    
    public void buscarResultados(String fecha, DefaultTableModel modelo, JLabel ganadorL, JLabel totalL, JLabel avisoL) {
        
        
        try {
            String sql = "SELECT * FROM premio_mayor WHERE fecha=?";
            PreparedStatement ps = null;
            
            ps = c.prepareCall(sql);
            ps.setString(1, fecha);
            ResultSet rs = ps.executeQuery();
            
            modelo.setRowCount(0);
            ganadorL.setText("Numero ganador: ");
            double total = 0;
            
            if (rs.next()) {
                
                String ganador = rs.getString("numero");
                ganadorL.setText("Numero ganador: " + ganador);
                
                sql = "SELECT * FROM venta, detalle_venta WHERE venta.factura=detalle_venta.factura AND fecha=? AND (numero=? OR numero=?)";
                ps = c.prepareCall(sql);
                ps.setString(1, fecha);
                ps.setString(2, ganador);
                ps.setString(3, ganador.substring(1));
                rs = ps.executeQuery();
                
                while (rs.next()) {
                    
                    String numero = rs.getString("numero");
                    
                    sql = "SELECT * FROM premio_peso WHERE cifras=?";
                    ps = c.prepareCall(sql);
                    ps.setInt(1, numero.length());
                    ResultSet rsp = ps.executeQuery();
                    
                    if (rsp.next()) {
                        
                        double monto = rs.getDouble("valor") * rsp.getDouble("premio");
                        double impuesto = monto * rsp.getDouble("impuesto") / 100;
                        
                        Object fila[] = {rs.getString("factura"),numero,monto,impuesto};
                        modelo.addRow(fila);
                        
                        total = total + monto;
                        
                        
                    }
                    
                }
                
            } else {
                avisoL.setText("No hay numero ganador para esa fecha.");
                
            }
            
            
            totalL.setText("Total a pagar: " + total);
            
            c.close();
            
        } catch(Exception e) {
            System.out.println("Error "+e);
        }
        
    }
    
}