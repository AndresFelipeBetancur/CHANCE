package gui;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;


public class ConfiguracionInicial extends JDialog {
    JLabel msj,lusuario, lcontraseña;
    JTextField usuario,contraseña;
    
    JButton aceptar, cerrar;
    
    boolean valido = false;
    
    public ConfiguracionInicial (JFrame f, boolean modal, boolean valido) {
        
        super(f,modal);
        
        
        Container c = getContentPane();
        setLayout(new FlowLayout());
        
        msj = new JLabel("Porfavor ingrese el usuario root y la contraseña de su mysql");
        
        lusuario = new JLabel("Usuario root:");
        usuario = new JTextField(15);
        
        lcontraseña = new JLabel("Contraseña:");
        contraseña = new JTextField(15);
        
        aceptar = new JButton("Aceptar");
        cerrar = new JButton("Cerrar");
        
        c.add(msj);
        c.add(lusuario);
        c.add(usuario);
        
        c.add(lcontraseña);
        c.add(contraseña);
        
        c.add(aceptar);
        c.add(cerrar);
        
        aceptar.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
                crearUsuario(valido);
                
            } 
            
        });
        
        
        
        
        cerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            } 
        });
        
    }
    
    public void crearUsuario(boolean valido){
        
        String url="jdbc:mysql://localhost:3306/";
        Connection con = null;
        PreparedStatement ps = null;
        
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            con= DriverManager.getConnection(url,usuario.getText(),new String(contraseña.getText()));
            
            String sql = "CREATE USER IF NOT EXISTS 'apuestasu'@'localhost' IDENTIFIED BY 'apuestas123'";
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            
            sql = "GRANT CREATE, DROP, SELECT, INSERT, UPDATE, DELETE, REFERENCES ON *.* TO 'apuestasu'@'localhost'";
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
            
            con.close();
            valido = true;
            this.valido = valido;
            dispose();
        }
        catch(Exception e)
        {
            Informacion in = new Informacion(null,true,"No se pudo crear el usuario");
            in.setSize(300,200);
            in.setVisible(true);
            System.out.println("Error: "+e);
        }
        
    }
    
}