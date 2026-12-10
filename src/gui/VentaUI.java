/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gui;

import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentaUI extends JDialog {

    JLabel fechaL, horaL, clienteL, numeroL, valorL;
    JLabel subtotalL, impuestoL, totalL, avisoL;

    JTextField fechaT, horaT, clienteT, numeroT, valorT;
    JTextField subtotalT, impuestoT, totalT;

    JButton agregar, eliminar, guardar, cerrar;

    JTable tabla;
    DefaultTableModel modelo;
    JScrollPane scroll;

    int codigoVendedor;

    public VentaUI(JDialog f, boolean modal, int cod) {
        super(f, modal);

        codigoVendedor = cod;

        Container c = getContentPane();
        setLayout(new FlowLayout());

        fechaL = new JLabel("Fecha");
        fechaT = new JTextField(10);
        fechaT.setEditable(false);

        horaL = new JLabel("Hora");
        horaT = new JTextField(8);
        horaT.setEditable(false);

        clienteL = new JLabel("Cliente");
        clienteT = new JTextField(35);

        numeroL = new JLabel("Numero");
        numeroT = new JTextField(35);

        valorL = new JLabel("Valor");
        valorT = new JTextField(35);

        agregar = new JButton("Agregar");
        eliminar = new JButton("Eliminar");

        modelo = new DefaultTableModel();
        modelo.addColumn("Numero");
        modelo.addColumn("Valor");
        modelo.addColumn("Impuesto");
        modelo.addColumn("Eliminar");

        tabla = new JTable(modelo);
        scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new java.awt.Dimension(440, 150));

        subtotalL = new JLabel("Subtotal");
        subtotalT = new JTextField("0", 10);
        subtotalT.setEditable(false);

        impuestoL = new JLabel("Impuesto");
        impuestoT = new JTextField("0", 10);
        impuestoT.setEditable(false);

        totalL = new JLabel("Total");
        totalT = new JTextField("0", 10);
        totalT.setEditable(false);

        guardar = new JButton("Guardar");
        cerrar = new JButton("Cerrar");
        avisoL = new JLabel(" ");

        c.add(fechaL);
        c.add(fechaT);
        c.add(horaL);
        c.add(horaT);
        c.add(clienteL);
        c.add(clienteT);
        c.add(numeroL);
        c.add(numeroT);
        c.add(valorL);
        c.add(valorT);
        c.add(agregar);
        c.add(eliminar);
        c.add(scroll);
        c.add(subtotalL);
        c.add(subtotalT);
        c.add(impuestoL);
        c.add(impuestoT);
        c.add(totalL);
        c.add(totalT);
        c.add(guardar);
        c.add(cerrar);
        c.add(avisoL);

        actualizarFechaHora();

        agregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarNumeros();
            }
        });

        numeroT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarNumeros();
            }
        });

        valorT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                agregarNumeros();
            }
        });

        eliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminarNumeros();
            }
        });

        guardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarVenta();
            }
        });

        cerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        setTitle("Ventas");
        setSize(500, 450);
        setLocationRelativeTo(null);
    }

    public void actualizarFechaHora() {
        Date fecha = new Date();

        fechaT.setText(new SimpleDateFormat("dd-MM-yyyy").format(fecha));
        horaT.setText(new SimpleDateFormat("HH:mm").format(fecha));
    }

    public void agregarNumeros() {
        String numerosTexto = numeroT.getText().trim();
        String valoresTexto = valorT.getText().trim();

        if (numerosTexto.equals("") || valoresTexto.equals("")
                || clienteT.getText().trim().equals("")) {
            avisoL.setText("Complete cliente, numeros y valores.");
            return;
        }

        String[] numeros = numerosTexto.split("\\+");
        String[] valores = valoresTexto.split("\\+");

        if (numeros.length != valores.length) {
            avisoL.setText("Cada numero debe tener un valor.");
            return;
        }

        if (numeros.length + modelo.getRowCount() > 10) {
            avisoL.setText("La venta permite maximo 10 numeros.");
            return;
        }

        int[] valoresNumericos = new int[valores.length];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i].trim();
            valores[i] = valores[i].trim();

            if (!(numeros[i].length() == 3 || numeros[i].length() == 4)
                    || !esNumero(numeros[i])) {
                avisoL.setText("Cada numero debe tener 3 o 4 cifras.");
                return;
            }

            if (!esNumero(valores[i])) {
                avisoL.setText("Los valores deben ser numeros enteros.");
                return;
            }

            valoresNumericos[i] = Integer.parseInt(valores[i]);

            if (valoresNumericos[i] <= 0) {
                avisoL.setText("El valor debe ser mayor que cero.");
                return;
            }
        }

        for (int i = 0; i < numeros.length; i++) {
            /*
             * El impuesto se debe consultar en la base de datos
             * segun la configuracion de premios por peso apostado.
             * Por ahora queda en cero mientras se conecta la BD.
             */
            int impuesto = 0;

            modelo.addRow(new Object[] {
                numeros[i], valoresNumericos[i], impuesto, Boolean.FALSE
            });
        }

        numeroT.setText("");
        valorT.setText("");

        avisoL.setText("Numeros agregados.");
        calcularTotales();
    }

    public boolean esNumero(String dato) {
        if (dato.length() == 0) {
            return false;
        }

        for (int i = 0; i < dato.length(); i++) {
            if (!Character.isDigit(dato.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    public void eliminarNumeros() {
        for (int i = modelo.getRowCount() - 1; i >= 0; i--) {
            Object seleccionado = modelo.getValueAt(i, 3);

            if (Boolean.TRUE.equals(seleccionado)) {
                modelo.removeRow(i);
            }
        }

        calcularTotales();
        avisoL.setText("Filas seleccionadas eliminadas.");
    }

    public void calcularTotales() {
        int subtotal = 0;
        int impuesto = 0;

        for (int i = 0; i < modelo.getRowCount(); i++) {
            subtotal = subtotal + Integer.parseInt(
                    modelo.getValueAt(i, 1).toString());

            impuesto = impuesto + Integer.parseInt(
                    modelo.getValueAt(i, 2).toString());
        }

        subtotalT.setText(String.valueOf(subtotal));
        impuestoT.setText(String.valueOf(impuesto));
        totalT.setText(String.valueOf(subtotal + impuesto));
    }

    public void guardarVenta() {
        if (clienteT.getText().trim().equals("")
                || modelo.getRowCount() == 0) {
            avisoL.setText("Ingrese el cliente y agregue numeros.");
            return;
        }

        avisoL.setText("Falta conectar el guardado a la BD.");

        System.out.println("Vendedor: " + codigoVendedor);
        System.out.println("Pendiente: guardar factura y detalle.");
    }
}