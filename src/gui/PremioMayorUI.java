package gui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import premios.*;
import bd.Premiobd;

public class PremioMayorUI extends JDialog {

    Container c;
    
    Ganadores ganador;
    
    JLabel tituloL, fechaL, numeroL, inicioL, finL, avisoL;

    JTextField fechaT, numeroT, inicioT, finT;

    JButton guardarB, buscarB, modificarB, cerrarB;

    JTextArea resultadoA;

    public PremioMayorUI(String nombre) {

        setTitle("Premio Mayor");
        setSize(400, 450);

        c = getContentPane();
        c.setLayout(new FlowLayout());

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
        
        guardarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               guardarGanador(nombre,fechaT,numeroT,avisoL);
               
           } 
        });
        
        
        modificarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               modificarGanador(nombre,fechaT,numeroT,avisoL);
               
           } 
        });
        
        buscarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               buscarGanadores(nombre,inicioT,avisoL);
               
           } 
        });
        
        cerrarB.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
               dispose();
               
           } 
        });
        
        

        setVisible(true);
    }

   

    public void guardarGanador(String nombre, JTextField fechaT, JTextField numeroT, JLabel avisoL) {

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

        Ganadores ganador = new Ganadores();
        ganador.setFecha(fecha);
        ganador.setNumero(numero);
        
        Premiobd pb = new Premiobd(nombre);
        
        if (!pb.guardarMayor(ganador)) {
            avisoL.setText("No se guardo, revise si ya existe esa fecha.");
            return;
        }

        avisoL.setText("Numero ganador guardado.");

        fechaT.setText("");
        numeroT.setText("");
    }

    public void modificarGanador(String nombre, JTextField fechaT, JTextField numeroT, JLabel avisoL) {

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

        Ganadores ganador = new Ganadores();
        ganador.setFecha(fecha);
        ganador.setNumero(numero);
        
        Premiobd pb = new Premiobd(nombre);
        
        if (pb.modificarMayor(ganador)) {
            avisoL.setText("Numero ganador modificado.");
            fechaT.setText("");
            numeroT.setText("");
        } else {
            avisoL.setText("No existe un ganador para esa fecha.");
        }
    }

    public void buscarGanadores(String nombre, JTextField inicioT,JLabel avisoL) {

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

        Premiobd pb = new Premiobd(nombre);
        pb.buscarMayor(inicio, fin, resultadoA);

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