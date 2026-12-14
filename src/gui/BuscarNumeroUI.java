
package gui;

import bd.ConsultasBD;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class BuscarNumeroUI extends JDialog {

    JLabel numeroL, fechaL, avisoL;

    JTextField numeroT, fechaT;

    JButton buscar, nuevo, cerrar;

    JTextArea area;
    JScrollPane scroll;

    String nombreBD;
    ConsultasBD consultas;

    public BuscarNumeroUI(JDialog f, boolean modal, String nombreBD) {
        super(f, modal);

        this.nombreBD = nombreBD;
        consultas = new ConsultasBD(nombreBD);

        Container c = getContentPane();
        setLayout(new FlowLayout());

        numeroL = new JLabel("Numero ganador");
        numeroT = new JTextField(10);

        fechaL = new JLabel("Fecha (dd-MM-yyyy)");
        fechaT = new JTextField(10);

        buscar = new JButton("Buscar");

        area = new JTextArea(15, 38);
        area.setEditable(false);

        scroll = new JScrollPane(area);

        nuevo = new JButton("Nuevo");
        cerrar = new JButton("Cerrar");

        avisoL = new JLabel(" ");

        c.add(numeroL);
        c.add(numeroT);
        c.add(fechaL);
        c.add(fechaT);
        c.add(buscar);
        c.add(scroll);
        c.add(nuevo);
        c.add(cerrar);
        c.add(avisoL);

        buscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarGanadores();
            }
        });

        fechaT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarGanadores();
            }
        });

        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                numeroT.setText("");
                fechaT.setText("");
                area.setText("");
                avisoL.setText(" ");
            }
        });

        cerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                consultas.cerrarConexion();
                dispose();
            }
        });

        setTitle("Buscar numero");
        setSize(450, 400);
        setLocationRelativeTo(null);
    }

    public void buscarGanadores() {

        String numero = numeroT.getText().trim();
        String fecha = fechaT.getText().trim();

        if (numero.length() != 4 || !esNumero(numero)) {
            avisoL.setText("El numero ganador debe tener 4 cifras.");
            return;
        }

        if (fecha.equals("")) {
            avisoL.setText("Ingrese la fecha.");
            return;
        }

        String resultado = consultas.buscarNumero(numero, fecha);

        area.setText(resultado);
        avisoL.setText("Busqueda finalizada.");
    }

    public boolean esNumero(String dato) {

        for (int i = 0; i < dato.length(); i++) {
            if (!Character.isDigit(dato.charAt(i))) {
                return false;
            }
        }

        return dato.length() > 0;
    }
}
