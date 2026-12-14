package gui;

import bd.ConsultasBD;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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

    String nombreBD;
    ConsultasBD consultas;

    public CuadreCajaUI(JDialog f, boolean modal, String nombreBD) {
        super(f, modal);

        this.nombreBD = nombreBD;
        consultas = new ConsultasBD(nombreBD);

        Container c = getContentPane();
        setLayout(new FlowLayout());

        fechaL = new JLabel("Fecha (dd-MM-yyyy)");
        fechaT = new JTextField(12);

        vendedorL = new JLabel("Vendedor");

        vendedorC = new JComboBox<String>();

        ArrayList<String> vendedores = consultas.obtenerVendedores();

        for (int i = 0; i < vendedores.size(); i++) {
            vendedorC.addItem(vendedores.get(i));
        }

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
                consultas.cerrarConexion();
                dispose();
            }
        });

        setTitle("Cuadre de caja");
        setSize(350, 300);
        setLocationRelativeTo(null);
    }

    public void buscarVentas() {

        String fecha = fechaT.getText().trim();

        if (!validarFecha(fecha)) {
            avisoL.setText("Ingrese una fecha valida.");
            return;
        }

        if (vendedorC.getSelectedItem() == null) {
            avisoL.setText("No hay vendedores registrados.");
            return;
        }

        String vendedor = vendedorC.getSelectedItem().toString();

        int posicion = vendedor.indexOf(" - ");

        int codigo = Integer.parseInt(vendedor.substring(0, posicion));

        String[] datos = consultas.buscarCuadreVendedor(fecha, codigo);

        cantidadT.setText(datos[0]);
        totalT.setText(datos[1]);

        if (datos[0].equals("Error")) {
            avisoL.setText("Error al consultar las ventas.");
        } else {
            avisoL.setText("Cuadre del vendedor realizado.");
        }
    }

    public void buscarTodasLasVentas() {

        String fecha = fechaT.getText().trim();

        if (!validarFecha(fecha)) {
            avisoL.setText("Ingrese una fecha valida.");
            return;
        }

        String[] datos = consultas.buscarCuadreTodos(fecha);

        cantidadT.setText(datos[0]);
        totalT.setText(datos[1]);

        if (datos[0].equals("Error")) {
            avisoL.setText("Error al consultar las ventas.");
        } else {
            avisoL.setText("Cuadre general realizado.");
        }
    }

    public boolean validarFecha(String fecha) {

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
            formato.setLenient(false);

            Date fechaConvertida = formato.parse(fecha);

            return true;

        } catch (Exception e) {
            return false;
        }
    }
}