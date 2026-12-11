package gui;
import bd.Conexion;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


public class CrearBaseUI extends JDialog {
    JLabel titulo,msj;
    JButton guardar,cerrar;
    JTextField nombreB;
    
    String nombreBD = "";
    
    public CrearBaseUI (JFrame f, boolean modal,String nombreBD) {
        super(f,modal);
        Container c = getContentPane();
        setLayout(new FlowLayout());
        JLabel msj = new JLabel("");
        JLabel titulo = new JLabel("Porfavor ingrese el nombre de la base de datos: ");
        
        nombreB = new JTextField(20);
        guardar = new JButton("Guardar");
        c.add(msj);
        c.add(titulo);
        c.add(nombreB);
        c.add(guardar);
        
        guardar.addActionListener(new ActionListener() {
            
            
            public void actionPerformed(ActionEvent e) {
                CrearBD(nombreB,nombreBD);
                
            } 
        });
        
    }
    
    public void CrearBD(JTextField nombreB,String nombreBD) {
        if(nombreB.getText().length() > 1) {
                    
            nombreBD = nombreB.getText();
            
            Conexion cn = new Conexion();
            cn.CrearBD(nombreBD);
            this.nombreBD = nombreBD;
            Informacion in = new Informacion(null,true,"La base de datos fue creada con exito. ");
            in.setSize(300,200);
            in.setVisible(true);
            
            dispose();
                    
        } else {
            msj.setText("Nombre no valido ");
          }
    }
    
}
