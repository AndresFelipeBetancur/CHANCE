package gui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.ArrayList;

public class PremioMayorUI extends JDialog implements ActionListener {

    Container c;

    JLabel tituloL, fechaL, numeroL, inicioL, finL, avisoL;

    JTextField fechaT, numeroT, inicioT, finT;

    JButton guardarB, buscarB, modificarB, cerrarB;

    JTextArea resultadoA;

    ArrayList<String[]> ganadores;

    public PremioMayorUI() {

        setTitle("Premio Mayor");
        setSize(400, 450);

        c = getContentPane();
        c.setLayout(new FlowLayout());

        ganadores = new ArrayList<String[]>();

        tituloL = new JLabel("REGISTRO DE PREMIO MAYOR");

        fechaL = new JLabel("Fecha (AAAA-MM-DD):");
        numeroL = new JLabel("Numero ganador (4 cifras):");

        fechaT = new JTextField(12);
        numeroT = new JTextField(12);

        guardarB = new JButton("Guardar");
        modificarB = new JButton("Modificar");

        inicioL = new JLabel("Fecha inicial (AAAA-MM-DD):");
        finL = new JLabel("Fecha final (AAAA-MM-DD):");

        inicioT = new JTextField(12);
        finT = new JTextField(12);

        buscarB = new JButton("Buscar");

        resultadoA = new JTextArea(10, 30);
        resultadoA.setEditable(false);

        avisoL = new JLabel(" ");

        cerrarB = new JButton("Cerrar");

        c.add(tituloL);

        c.add(fechaL);
        c.add(fechaT);

        c.add(numeroL);
        c.add(numeroT);

        c.add(guardarB);
        c.add(modificarB);

        c.add(inicioL);
        c.add(inicioT);

        c.add(finL);
        c.add(finT);

        c.add(buscarB);

        c.add(new JScrollPane(resultadoA));

        c.add(avisoL);
        c.add(cerrarB);

        guardarB.addActionListener(this);
        modificarB.addActionListener(this);
        buscarB.addActionListener(this);
        cerrarB.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guardarB) {
            guardarGanador();
        }

        if (e.getSource() == modificarB) {
            modificarGanador();
        }

        if (e.getSource() == buscarB) {
            buscarGanadores();
        }

        if (e.getSource() == cerrarB) {
            dispose();
        }
    }

    public void guardarGanador() {

        String fecha = fechaT.getText().trim();
        String numero = numeroT.getText().trim();

        if (fecha.equals("") || numero.equals("")) {
            avisoL.setText("Complete la fecha y el numero.");
            return;
        }

        if (!fechaValida(fecha)) {
            avisoL.setText("La fecha debe tener formato AAAA-MM-DD.");
            return;
        }

        if (numero.length() != 4 || !esNumero(numero)) {
            avisoL.setText("El numero ganador debe tener 4 cifras.");
            return;
        }

        for (int i = 0; i < ganadores.size(); i++) {

            if (ganadores.get(i)[0].equals(fecha)) {
                avisoL.setText("Ya existe un ganador para esa fecha.");
                return;
            }
        }

        String[] ganador = new String[2];

        ganador[0] = fecha;
        ganador[1] = numero;

        ganadores.add(ganador);

        avisoL.setText("Numero ganador guardado.");

        fechaT.setText("");
        numeroT.setText("");
    }

    public void modificarGanador() {

        String fecha = fechaT.getText().trim();
        String numero = numeroT.getText().trim();

        if (fecha.equals("") || numero.equals("")) {
            avisoL.setText("Ingrese la fecha y el nuevo numero.");
            return;
        }

        if (!fechaValida(fecha)) {
            avisoL.setText("La fecha debe tener formato AAAA-MM-DD.");
            return;
        }

        if (numero.length() != 4 || !esNumero(numero)) {
            avisoL.setText("El numero debe tener 4 cifras.");
            return;
        }

        for (int i = 0; i < ganadores.size(); i++) {

            if (ganadores.get(i)[0].equals(fecha)) {

                ganadores.get(i)[1] = numero;

                avisoL.setText("Numero ganador modificado.");

                fechaT.setText("");
                numeroT.setText("");

                return;
            }
        }

        avisoL.setText("No existe un ganador para esa fecha.");
    }

    public void buscarGanadores() {

        String inicio = inicioT.getText().trim();
        String fin = finT.getText().trim();

        if (inicio.equals("") || fin.equals("")) {
            avisoL.setText("Ingrese las dos fechas.");
            return;
        }

        if (!fechaValida(inicio) || !fechaValida(fin)) {
            avisoL.setText("Use el formato AAAA-MM-DD.");
            return;
        }

        if (inicio.compareTo(fin) > 0) {
            avisoL.setText("La fecha inicial no puede ser mayor.");
            return;
        }

        resultadoA.setText("");

        boolean encontrado = false;

        for (int i = 0; i < ganadores.size(); i++) {

            String fecha = ganadores.get(i)[0];
            String numero = ganadores.get(i)[1];

            if (fecha.compareTo(inicio) >= 0 && fecha.compareTo(fin) <= 0) {

                resultadoA.append("Fecha: " + fecha + "\n");
                resultadoA.append("Numero ganador: " + numero + "\n");

                encontrado = true;
            }
        }

        if (!encontrado) {
            resultadoA.setText("No hay ganadores en ese rango de fechas.");
        }

        avisoL.setText("Consulta terminada.");
    }

    public boolean esNumero(String texto) {
    for (int i = 0; i < texto.length(); i++) {
        if (texto.charAt(i) < '0' || texto.charAt(i) > '9') {
            return false;
        }
    }
    return true;
}

    public boolean fechaValida(String fecha) {
        if (fecha.length() != 10) {
            return false;
        }

        if (fecha.charAt(4) != '-' || fecha.charAt(7) != '-') {
            return false;
        }

        String anio = fecha.substring(0, 4);
        String mes = fecha.substring(5, 7);
        String dia = fecha.substring(8, 10);

        if (esNumero(anio) && esNumero(mes) && esNumero(dia)) {
            int m = Integer.parseInt(mes);
            int d = Integer.parseInt(dia);

            if (m >= 1 && m <= 12 && d >= 1 && d <= 31) {
                return true;
            }
        }

        return false;
    }
}

