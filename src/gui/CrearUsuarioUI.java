/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import usuarios.*;
import bd.*;
/**
 *
 * @author abeta
 */
public class CrearUsuarioUI extends JDialog {
    Usuario u;
    JLabel nomL, apeL, usuarioL, contraseñaL;
    JTextField nomT, apeT, usuarioT, contraseñaT;
    JButton guardar;
    
    
    public CrearUsuarioUI(JFrame f, boolean modal, int cod, String nombreBD) {
        super(f,modal);
        
        Container c = getContentPane();
        setLayout(new FlowLayout());
        
        
        nomL = new JLabel("Nombre");
        apeL = new JLabel("Apellido");
        usuarioL = new JLabel("Usuario");
        contraseñaL = new JLabel("Contraseña");
        
        nomT = new JTextField(30);
        apeT = new JTextField(30);
        usuarioT = new JTextField(30);
        contraseñaT = new JTextField(30);
        
        guardar = new JButton("Guardar");
        
        c.add(nomL);
        c.add(nomT);
        
        c.add(apeL);
        c.add(apeT);
        
        c.add(usuarioL);
        c.add(usuarioT);
        
        c.add(contraseñaL);
        c.add(contraseñaT);
        
        c.add(guardar);
        
        guardar.addActionListener(new ActionListener() {
            
            
            
            public void actionPerformed(ActionEvent e) {
               Guardar(cod,nomT,apeT,usuarioT,contraseñaT,nombreBD);
               
           } 
        });
    }
    
    
    public void Guardar (int cod, JTextField nomT, JTextField apeT, JTextField usuarioT, JTextField contraseñaT,String nombreBD) {

        boolean bandera = true;

        String nombre = nomT.getText();
        String apellido = apeT.getText();
        String usuario = usuarioT.getText();
        String contraseña = contraseñaT.getText();

        if (nombre.length() < 1 || apellido.length() < 1 || usuario.length() < 1 || contraseña.length() < 1) {
            bandera = false;
        }

        if (bandera == true) {

            u = new Usuario();
            u.setNombre(nombre);
            u.setApellidos(apellido);
            u.setUsuario(usuario);
            u.setContraseña(contraseña);

            Usuariobd ub = new Usuariobd(nombreBD);

            boolean guardado = ub.guardarUsuario(u);

            if (guardado == true) {

                u.setCodigo(ub.getCodigoUsuario());
                cod = cod + 1;
                Informacion in = new Informacion(null, true, "El usuario se creo correctamente, su codigo es: " + cod);
                in.setSize(300,200);
                in.setVisible(true);

                dispose();

            } else {

                u = null;

                Informacion in = new Informacion(null, true, "No se pudo crear al usuario.");
                in.setSize(300,200);
                in.setVisible(true);
            }

        } else {

            Informacion in = new Informacion(null, true, "No se pudo crear al usuario..");
            in.setSize(300,200);
            in.setVisible(true);
        }
    }
}
