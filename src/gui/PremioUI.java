package gui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import premios.Premio;
import bd.Premiobd;


public class PremioUI extends JDialog {
    
    Premio p;
    
    Container c;
    JLabel tituloL, premio3L, premio4L, impuesto3L, impuesto4L, avisoL;
    JTextField premio3T, premio4T, impuesto3T, impuesto4T;

    JButton guardarB, cerrarB;

    public PremioUI(String nombre) {

        setTitle("Configuracion de premios");
        setSize(350, 300);

        c = getContentPane();
        c.setLayout(new FlowLayout());

        tituloL = new JLabel("CONFIGURAR PREMIOS");

        premio3L = new JLabel("Premio por 3 cifras:");
        premio4L = new JLabel("Premio por 4 cifras:");

        impuesto3L = new JLabel("Impuesto 3 cifras (%):");
        impuesto4L = new JLabel("Impuesto 4 cifras (%):");

        premio3T = new JTextField(10);
        premio4T = new JTextField(10);

        impuesto3T = new JTextField(10);
        impuesto4T = new JTextField(10);

        avisoL = new JLabel(" ");

        guardarB = new JButton("Guardar");
        cerrarB = new JButton("Cerrar");

        c.add(tituloL);

        c.add(premio3L);
        c.add(premio3T);

        c.add(premio4L);
        c.add(premio4T);

        c.add(impuesto3L);
        c.add(impuesto3T);

        c.add(impuesto4L);
        c.add(impuesto4T);

        c.add(guardarB);
        c.add(cerrarB);

        c.add(avisoL);
        
        guardarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               guardarPremios(nombre,premio3T,premio4T,impuesto3T,impuesto4T);
               
           } 
        });
        
        
        cerrarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               dispose();
               
           } 
        });
        
       

        setVisible(true);
    }

    

    public void guardarPremios(String nombre, JTextField premio3T, JTextField premio4T, JTextField impuesto3T, JTextField impuesto4T) {

        String p3 = premio3T.getText().trim();
        String p4 = premio4T.getText().trim();

        String i3 = impuesto3T.getText().trim();
        String i4 = impuesto4T.getText().trim();

        if (p3.equals("") || p4.equals("") || i3.equals("") || i4.equals("")) {

            avisoL.setText("Complete todos los campos.");
            return;
        }

        try {

            double premio3 = Double.parseDouble(p3);
            double premio4 = Double.parseDouble(p4);

            double impuesto3 = Double.parseDouble(i3);
            double impuesto4 = Double.parseDouble(i4);

            if (premio3 <= 0 || premio4 <= 0) {
                avisoL.setText("Los premios deben ser positivos.");
                return;
            }

            if (impuesto3 < 0 || impuesto3 > 100 || impuesto4 < 0 || impuesto4 > 100) {

                avisoL.setText("El impuesto debe estar entre 0 y 100.");
                return;
                
            }

            
            
            p = new Premio();
            p.setNumero3((int)premio3);
            p.setNumero4((int)premio4);
            p.setNumero3((int)impuesto3);
            p.setNumero4((int)impuesto4);
            
            Premiobd pb = new Premiobd(nombre);
            
            pb.guardarPremio(p);
            
            Informacion in = new Informacion(null, true, "Premios guardados correctamente \n "+" Premio 3 cifras: " + premio3+"\n"+" Premio 4 cifras: " + premio4+" Impuesto 3 cifras: " + impuesto3+"\n"+
            " Impuesto 4 cifras: " + impuesto4);
            
            
            in.setSize(800,200);
            in.setVisible(true);
            
            

        } catch (NumberFormatException ex) {

            avisoL.setText("Ingrese solamente valores numericos.");
        }
    }
}

