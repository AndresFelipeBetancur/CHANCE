/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package gui;
import bd.VentasBD;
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
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentaUI extends JDialog {

    JLabel fechaL, horaL, clienteL, numeroL, valorL;
    JLabel subtotalL, impuestoL, totalL, avisoL;

    JTextField fechaT, horaT, clienteT, numeroT, valorT;
    JTextField subtotalT, impuestoT, totalT;

    JButton agregar, eliminar, guardar, cerrar;

    JTextArea area;
    DefaultTableModel modelo;
    JScrollPane scroll;
    String nombreBD;
    int codigoVendedor;
    VentasBD ventas;
    int factura = 0;
    boolean ventaGuardada = false;

    public VentaUI(JDialog f, boolean modal, int cod, String nombreBD) {
        super(f, modal);

        codigoVendedor = cod;
        this.nombreBD = nombreBD;
        ventas = new VentasBD(nombreBD);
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
        modelo.addColumn("ID");

        area = new JTextArea(10, 35);
        area.setEditable(false);
        
        scroll = new JScrollPane(area,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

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
                if (factura != 0 && ventaGuardada == false) {
                    ventas.cancelarVenta(factura);
                }

                ventas.cerrarConexion();
                dispose();
            }
        });

        setTitle("Ventas");
        setSize(500, 450);
        setLocation(200, 150);
    }

    public void actualizarFechaHora() {
        Date fecha = new Date();

        fechaT.setText(new SimpleDateFormat("dd-MM-yyyy").format(fecha));
        horaT.setText(new SimpleDateFormat("HH:mm").format(fecha));
    }

    public void agregarNumeros() {
        String numerosTexto = numeroT.getText();
        String valoresTexto = valorT.getText();

        if (numerosTexto.equals("") || valoresTexto.equals("")|| clienteT.getText().equals("")) {avisoL.setText("Complete cliente, numeros y valores.");
            return;
        }

        String[] numeros = numerosTexto.split("\\+");
        String[] valores = valoresTexto.split("\\+");

        if (numeros.length != valores.length) {avisoL.setText("Cada numero debe tener un valor.");
            return;
        }

        if (numeros.length + modelo.getRowCount() > 10) {avisoL.setText("La venta permite maximo 10 numeros.");
            return;
        }

        int[] valoresNumericos = new int[valores.length];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = numeros[i];
            valores[i] = valores[i];

            if (!(numeros[i].length() == 3 || numeros[i].length() == 4)|| !esNumero(numeros[i])) {avisoL.setText("Cada numero debe tener 3 o 4 cifras.");
                return;
            }

            if (!esNumero(valores[i])) {avisoL.setText("Los valores deben ser numeros enteros.");
                return;
            }

            valoresNumericos[i] = Integer.parseInt(valores[i]);

            if (valoresNumericos[i] <= 0) {avisoL.setText("El valor debe ser mayor que cero.");
                return;
            }
        }
        if (factura == 0) {
            factura = ventas.iniciarVenta(
                fechaT.getText(),
                horaT.getText(),
                clienteT.getText(),
                codigoVendedor
            );

            if (factura == 0) {
                avisoL.setText("Error al crear la factura.");
                return;
            }
        }


        for (int i = 0; i < numeros.length; i++) {

            int impuesto = (int) (valoresNumericos[i] * ventas.buscarImpuesto(numeros[i].length()) / 100);

            int id = ventas.agregarDetalle(
                factura,
                numeros[i],
                valoresNumericos[i],
                impuesto
            );

            if (id != 0) {
                modelo.addRow(new Object[] {
                    numeros[i],
                    valoresNumericos[i],
                    impuesto,
                    id
                });
            } else {
                avisoL.setText("Error al guardar uno de los numeros.");
            }
        }


        numeroT.setText("");
        valorT.setText("");
        actualizarArea();
        avisoL.setText("Numeros agregados.");
        calcularTotales();
    }
    
    public void actualizarArea() {
        area.setText("");

        area.append("Numero       Valor      Impuesto\n");
        area.append("---------------------------------\n");

        for (int i = 0; i < modelo.getRowCount(); i++) {
            area.append(
                modelo.getValueAt(i, 0) + "          " +
                modelo.getValueAt(i, 1) + "          " +
                modelo.getValueAt(i, 2) + "\n"
            );
        }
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
        if (modelo.getRowCount() == 0) {
            avisoL.setText("No hay numeros para eliminar.");
            return;
        }

        int fila = modelo.getRowCount() - 1;

        int id = Integer.parseInt(
            modelo.getValueAt(fila, 3).toString()
        );

        if (ventas.eliminarDetalle(id)) {

            modelo.removeRow(fila);

            actualizarArea();
            calcularTotales();

            avisoL.setText("Numero eliminado de la base de datos.");

        } else {
            avisoL.setText("No se pudo eliminar el numero.");
        }
    }

    public void calcularTotales() {
        int subtotal = 0;
        int impuesto = 0;

        for (int i = 0; i < modelo.getRowCount(); i++) {subtotal = subtotal + Integer.parseInt(modelo.getValueAt(i, 1).toString());

            impuesto = impuesto + Integer.parseInt(modelo.getValueAt(i, 2).toString());
        }

        subtotalT.setText("" + subtotal);
        impuestoT.setText("" + impuesto);
        totalT.setText("" + (subtotal + impuesto));
    }

    public void guardarVenta() {

        if (clienteT.getText().equals("") || modelo.getRowCount() == 0) {
            avisoL.setText("Ingrese el cliente y agregue numeros.");
            return;
        }

        boolean guardado = ventas.actualizarTotales(
            factura,
            Integer.parseInt(subtotalT.getText()),
            Integer.parseInt(impuestoT.getText()),
            Integer.parseInt(totalT.getText())
        );

        if (guardado) {

            ventaGuardada = true;
            ventas.cerrarConexion();

            avisoL.setText("Venta guardada correctamente.");

        } else {
            avisoL.setText("Error al actualizar la factura.");
        }
}
}