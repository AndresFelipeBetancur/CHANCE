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
import bd.*;
/**
 *
 * @author abeta
 */
public class LogueoUI extends JDialog {
    JLabel usuario, contraseña, aviso, msj;
    JTextField usuarioT,contraseñaT;
    JButton Buscar;
    int codigoVendedor = -1;
    
    public LogueoUI(JFrame f, boolean modal, String nombreBD) {
        super(f,modal);
        
        Container c = getContentPane();
        c.setLayout(new FlowLayout());
        
        usuario = new JLabel("Usuario");
        contraseña = new JLabel("Contraseña");
        aviso = new JLabel("Aviso");
        msj = new JLabel("");
        Buscar = new JButton("Buscar");
        
        usuarioT = new JTextField(20);
        contraseñaT = new JTextField(20);
        
        c.add(usuario);
        c.add(usuarioT);
        c.add(contraseña);
        c.add(contraseñaT);
        c.add(Buscar);
        c.add(aviso);
        c.add(msj);
        
        Buscar.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
            
                buscarUsuario(usuarioT,nombreBD);
            
            }
        });
        
    }
    
    public void buscarUsuario(JTextField usuario,String nombreBD) {
        String usuarion = usuario.getText();
        Usuariobd bu = new Usuariobd(nombreBD);
        if (bu.loguearUsuario(msj, usuarioT, contraseñaT)) {
            codigoVendedor = bu.getCodigoUsuario();
            Informacion in = new Informacion(null,true,"El usuario se logueo con exito, ya puedes usar la app ");
            in.setSize(400,200);
            in.setVisible(true);
        } 
        
        
        
        
    }
    
    
}
