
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

public class BuscarFacturaUI extends JDialog {

    JLabel codigoL, avisoL;
    JTextField codigoT;

    JButton buscar, nuevo, cerrar;

    JTextArea area;
    JScrollPane scroll;

    String nombreBD;
    ConsultasBD consultas;

    public BuscarFacturaUI(JDialog f, boolean modal, String nombreBD) {
        super(f, modal);

        this.nombreBD = nombreBD;
        consultas = new ConsultasBD(nombreBD);

        Container c = getContentPane();
        setLayout(new FlowLayout());

        codigoL = new JLabel("Numero de factura");
        codigoT = new JTextField(15);

        buscar = new JButton("Buscar");
        nuevo = new JButton("Nuevo");
        cerrar = new JButton("Cerrar");

        area = new JTextArea(15, 38);
        area.setEditable(false);

        scroll = new JScrollPane(area);

        avisoL = new JLabel(" ");

        c.add(codigoL);
        c.add(codigoT);
        c.add(buscar);
        c.add(scroll);
        c.add(nuevo);
        c.add(cerrar);
        c.add(avisoL);

        buscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarFactura();
            }
        });

        codigoT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                buscarFactura();
            }
        });

        nuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                codigoT.setText("");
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

        setTitle("Buscar factura");
        setSize(450, 400);
        setLocationRelativeTo(null);
    }

    public void buscarFactura() {

        String codigo = codigoT.getText().trim();

        if (codigo.equals("")) {
            avisoL.setText("Ingrese el numero de factura.");
            return;
        }

        if (!esNumero(codigo)) {
            avisoL.setText("El codigo debe ser numerico.");
            return;
        }

        int factura = Integer.parseInt(codigo);

        String resultado = consultas.buscarFactura(factura);

        area.setText(resultado);
        avisoL.setText("Busqueda finalizada.");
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
}
