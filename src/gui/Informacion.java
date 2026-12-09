package gui;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Informacion extends JDialog {
    JLabel titulo;
    JButton cerrar;
    
    public Informacion (JFrame f, boolean modal,String info) {
        super(f,modal);
        Container c = getContentPane();
        setLayout(new FlowLayout());
        
        JLabel titulo = new JLabel(""+info);
        
        JButton cerrar = new JButton("Cerrar");
        
        c.add(titulo);
        c.add(cerrar);
        
        cerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            } 
        });
        
    }
    
    
    
}
