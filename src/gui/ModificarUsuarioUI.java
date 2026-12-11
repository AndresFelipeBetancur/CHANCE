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
import java.util.ArrayList;


/**
 *
 * @author abeta
 */
public class ModificarUsuarioUI extends JDialog {
    Usuario u;
    JLabel msj,codL,nomL, apeL, usuarioL, contraseñaL;
    JTextField codT,nomT, apeT, usuarioT, contraseñaT;
    JButton buscar,guardar;
    
    public  ModificarUsuarioUI(JFrame f, boolean modal,String nombreBD, ArrayList<Usuario> usuarios) {
        super(f,modal);
        
        Container c = getContentPane();
        setLayout(new FlowLayout());
        
        msj = new JLabel("");
        
        codL = new JLabel("Codigo");
        nomL = new JLabel("Nombre");
        apeL = new JLabel("Apellido");
        usuarioL = new JLabel("Usuario");
        contraseñaL = new JLabel("Contraseña");
        
        codT = new JTextField(15);
        nomT = new JTextField(30);
        apeT = new JTextField(30);
        usuarioT = new JTextField(30);
        contraseñaT = new JTextField(30);
        
        guardar = new JButton("Guardar");
        buscar = new JButton("Buscar");
        
        c.add(msj);
        
        c.add(codL);
        c.add(codT);
        c.add(buscar);
        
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
               Modificar(codT,nomT,apeT,usuarioT,contraseñaT,nombreBD,usuarios);
               
           } 
        });
        
        buscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               Buscar(codT,nomT,apeT,usuarioT,contraseñaT,nombreBD);
               
           } 
        });
        
        
    }
    
    public void Buscar (JTextField codT,JTextField nomT, JTextField apeT, JTextField usuarioT, JTextField contraseñaT,String nombreBD) {
        
        u = new Usuario();
        
        Usuariobd ub = new Usuariobd(nombreBD);
        ub.buscarUsuario(u,codT,nomT,apeT,usuarioT,contraseñaT);
        
    }
    
    
    
    public void Modificar(JTextField codT,JTextField nomT, JTextField apeT, JTextField usuarioT, JTextField contraseñaT,String nombreBD, ArrayList<Usuario> usuarios ) {
        
        u = new Usuario();
        
        String nombre = nomT.getText();
        String apellido = apeT.getText();
        String usuariom = usuarioT.getText();
        String contraseña = contraseñaT.getText();
        
        boolean bandera = true;
        
        if (nombre.length() < 1 || apellido.length() < 1 || usuariom.length() < 1 || contraseña.length() < 1) {
            bandera = false;
        }
        
        if (bandera == true) {
            Usuariobd ub = new Usuariobd(nombreBD);
            if (ub.modificarUsuario(msj, u, codT, nomT, apeT, usuarioT, contraseñaT)) {
                
                for (Usuario i: usuarios) {
                    i.setNombre(nombre);
                    i.setApellidos(apellido);
                    i.setUsuario(usuariom);
                    i.setContraseña(contraseña);
                    
                }
                
                
                Informacion in = new Informacion(null,true,"Se modifico al usuario correctamente.");
                in.setSize(300,200);
                in.setVisible(true);
            }
            
            
        }
        
        if (bandera == false) {
            Informacion in = new Informacion(null,true,"No se pudo modificar al usuario, ingrese datos validos.");
            in.setSize(300,200);
            in.setVisible(true);
        }
        
        dispose();
    }
}
