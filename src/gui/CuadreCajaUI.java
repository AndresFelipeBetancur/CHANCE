package gui;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class CuadreCajaUI extends JDialog {

    JLabel fechaL, vendedorL, cantidadL, totalL, avisoL;

    JTextField fechaT, cantidadT, totalT;

    JComboBox<String> vendedorC;

    JButton buscar, buscarTodos, cerrar;

    public CuadreCajaUI(JDialog f, boolean modal) {
        super(f, modal);

        Container c = getContentPane();
        setLayout(new FlowLayout());

        fechaL = new JLabel("Fecha (dd-MM-yyyy)");
        fechaT = new JTextField(12);

        vendedorL = new JLabel("Vendedor");

        vendedorC = new JComboBox<String>();

        cantidadL = new JLabel("Cantidad de ventas");
        cantidadT = new JTextField("0", 10);
        cantidadT.setEditable(false);

        totalL = new JLabel("Total vendido");
        totalT = new JTextField("0", 10);
        totalT.setEditable(false);

        buscar = new JButton("Buscar");
        buscarTodos = new JButton("Buscar todos");
        cerrar = new JButton("Cerrar");

        avisoL = new JLabel(" ");

        c.add(fechaL);
        c.add(fechaT);
        c.add(vendedorL);
        c.add(vendedorC);
        c.add(buscar);
        c.add(buscarTodos);
        c.add(cantidadL);
        c.add(cantidadT);
        c.add(totalL);
        c.add(totalT);
        c.add(cerrar);
        c.add(avisoL);

        buscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarVentas();
            }
        });

        fechaT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarVentas();
            }
        });

        buscarTodos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarTodasLasVentas();
            }
        });

        cerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setTitle("Cuadre de caja");
        setSize(350, 300);
        setLocationRelativeTo(null);
    }

    public void agregarVendedor(String nombre) {
        vendedorC.addItem(nombre);
    }

    public void buscarVentas() {
        String fecha = fechaT.getText().trim();

        if (fecha.equals("")) {
            avisoL.setText("Ingrese la fecha.");
            return;
        }

        if (vendedorC.getSelectedItem() == null) {
            avisoL.setText("No hay vendedores registrados.");
            return;
        }

        cantidadT.setText("0");
        totalT.setText("0");

        avisoL.setText("Falta conectar la consulta a la BD.");

        System.out.println("Vendedor: " + vendedorC.getSelectedItem());
        System.out.println("Fecha: " + fecha);
    }

    public void buscarTodasLasVentas() {
        String fecha = fechaT.getText().trim();

        if (fecha.equals("")) {
            avisoL.setText("Ingrese la fecha.");
            return;
        }

        cantidadT.setText("0");
        totalT.setText("0");

        avisoL.setText("Falta conectar la consulta a la BD.");

        System.out.println("Buscar todas las ventas del dia: " + fecha);
    }
}