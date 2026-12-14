/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bd;
import java.sql.*;
import javax.swing.JLabel;
import javax.swing.JTextField;
import usuarios.Usuario;
import gui.*;
/**
 *
 * @author abeta
 */

public class Usuariobd extends Conexion {
    Connection c;
    boolean logueo = false;
    int codigoUsuario = -1;
    public Usuariobd(String nombre) {
        c = conectar(nombre);
    }
    
    public int getCodigoUsuario() {
        return codigoUsuario;
    }
    
    public boolean guardarUsuario(Usuario usuario) {

        String sql = "INSERT INTO usuario(nombre,apellidos,usuario,contrasena) VALUES(?,?,?,?)";

        try {
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getUsuario());
            ps.setString(4, usuario.getContraseña());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                codigoUsuario = rs.getInt(1);
            }

            return true;

        } catch(Exception e) {
            System.out.println("Error al guardar usuario: " + e);
            return false;
        }
    }
    
    public void buscarUsuario(Usuario usuario, JTextField codT,JTextField nomT, JTextField apeT, JTextField usuarioT, JTextField contraseñaT) {
        
        int codigo = Integer.parseInt(codT.getText());
        String sql = "SELECT * FROM usuario WHERE codigo ='"+codigo+"'";
        ResultSet rs = null;
        

        try {
            Statement stm = c.createStatement();
            rs = stm.executeQuery(sql);
            if (rs.next() == true) {
                
                nomT.setText(rs.getString("nombre"));
                apeT.setText(rs.getString("apellidos"));
                usuarioT.setText(rs.getString("usuario"));
                contraseñaT.setText(rs.getString("contrasena"));
                
            } else {
                Informacion in = new Informacion(null,true,"Usuario no encontrado");
                in.setSize(300,200);
                in.setVisible(true);
            }

        } catch (Exception e) {
            System.out.println("Error "+e);
        }
    }   
    
    public boolean modificarUsuario(JLabel msj,Usuario usuario, JTextField codT, JTextField nomT, JTextField apeT, JTextField usuarioT, JTextField contraseñaT) {
        boolean existe = false;
        int codigo = Integer.parseInt(codT.getText());
        String sql = "SELECT * FROM usuario WHERE codigo ='"+codigo+"'";
        ResultSet rs = null;
        PreparedStatement ps = null;
        
        
        try {
            Statement stm = c.createStatement();
            rs = stm.executeQuery(sql);
            existe = rs.next();
            
            if (existe == true) {
                String nombre = nomT.getText();
                String apellidos = apeT.getText();
                String usuarion = usuarioT.getText();
                String contraseña = contraseñaT.getText();
                sql = "UPDATE usuario SET nombre = ?, apellidos = ?, usuario = ?, contrasena = ? WHERE codigo = ?";
                ps = c.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.setString(2, apellidos);
                ps.setString(3, usuarion);
                ps.setString(4, contraseña);
                ps.setInt(5, codigo);
                ps.executeUpdate();
                c.close();
                
                
            } else {
                msj.setText("No se encontro al usuario con el codigo: "+codigo);
            }
            
        } catch (Exception e) {
            System.out.println("Error "+e);
            existe = false;
        }
        
        return existe;
        
    }
    
    public boolean loguearUsuario(JLabel msj, JTextField usuario, JTextField contraseña) {
        String usuarion = usuario.getText();
        String contraseñan = contraseña.getText();
        
        
        String sql = "SELECT * FROM usuario WHERE usuario ='"+usuarion+"' AND contrasena ='"+contraseñan+"'";
        ResultSet rs = null;
        PreparedStatement ps = null;
        
        try {
            Statement stm = c.createStatement();
            rs = stm.executeQuery(sql);
            logueo = rs.next();
            
            if (logueo) {
                codigoUsuario = rs.getInt("codigo");
                c.close();
                logueo = true;
                msj.setText("Esta registrado. ");
            } else {
                msj.setText("No esta registrado ");
            }
            
        } catch (Exception e) {
            System.out.println("Error "+e);
            logueo = false;
        }
        
        
        return logueo;
    }
    
}
