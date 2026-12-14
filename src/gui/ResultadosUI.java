package gui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import bd.Premiobd;

public class ResultadosUI extends JDialog {

    Container c;

    JLabel tituloL, fechaL, ganadorL, totalL, avisoL;

    JTextField fechaT;

    JButton buscarB, cerrarB;

    JTable tabla;
    DefaultTableModel modelo;

    public ResultadosUI(JFrame f, boolean modal,String nombre) {
        
        super(f,modal);
        
        setTitle("Resultados");
        setSize(500, 400);

        c = getContentPane();
        c.setLayout(new FlowLayout());

        tituloL = new JLabel("NUMEROS GANADORES DEL DIA");

        fechaL = new JLabel("Fecha (AAAA-MM-DD):");

        fechaT = new JTextField(12);

        buscarB = new JButton("Buscar");
        cerrarB = new JButton("Cerrar");

        modelo = new DefaultTableModel();
        modelo.addColumn("Factura");
        modelo.addColumn("Numero");
        modelo.addColumn("Monto a pagar");
        modelo.addColumn("Impuesto");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        
        scroll.setPreferredSize(new Dimension(450,200));

        ganadorL = new JLabel("Numero ganador: ");

        totalL = new JLabel("Total a pagar: 0");

        avisoL = new JLabel(" ");

        c.add(tituloL);

        c.add(fechaL);
        c.add(fechaT);

        c.add(buscarB);

        c.add(ganadorL);

        c.add(scroll);

        c.add(totalL);

        c.add(avisoL);
        c.add(cerrarB);
        
        buscarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               buscarResultados(nombre,fechaT,avisoL);
               
           } 
        });
        
        
        cerrarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               dispose();
               
           } 
        });
        
        

        setVisible(true);
    }

    

    public void buscarResultados(String nombre, JTextField fechaT, JLabel avisoL) {

        String fecha = fechaT.getText();

        if (fecha.equals("")) {
            avisoL.setText("Ingrese la fecha.");
            return;
        }

        avisoL.setText(" ");

        Premiobd pb = new Premiobd(nombre);
        pb.buscarResultados(fecha, modelo, ganadorL, totalL, avisoL);
        
    }
}