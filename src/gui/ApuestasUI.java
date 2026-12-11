
package gui;

import bd.Conexion;
import bd.EliminarBase;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JDialog;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import usuarios.Usuario;

public class ApuestasUI extends JDialog {
    
    JMenuBar barra;
    JMenu baseD, usuario, venta, busqueda, cuadre, logeo;
    JMenuItem crearB,eliminarB,crearU,modificarU,vender,cuadreC,abrirS,cerrarS;
    
    
    boolean log = false;
    int usuarioIniciado = -1;
    int cod = 0;
    int codF = 0;
    
    boolean inicio = false;
    String nombreBD = "";
    
    ArrayList <Usuario> usuarios = new ArrayList<Usuario>();
    
    public ApuestasUI() {
        setSize(500,200);
        Container c = getContentPane();
        setLayout(new FlowLayout());
        
        barra = new JMenuBar();
        
        setJMenuBar(barra);
        
        baseD = new JMenu("Base datos");
        crearB = new JMenuItem("Crear BD");
        eliminarB = new JMenuItem("Eliminar BD");
        
        usuario = new JMenu("Usuario");
        crearU = new JMenuItem("Crear usuario");
        modificarU = new JMenuItem("Modificar usuario");
        
        venta = new JMenu("Ventas");
        vender = new JMenuItem("Vender");
        
        busqueda = new JMenu("Busqueda");
        
        cuadre = new JMenu("Cuadre caja");
        cuadreC = new JMenuItem("Cuadre");
        
        logeo = new JMenu("Logeo");
        abrirS = new JMenuItem("Abrir sesion");
        cerrarS = new JMenuItem("Cerrar sesion");
        
        barra.add(baseD);
        barra.add(usuario);
        barra.add(venta);
        barra.add(busqueda);
        barra.add(cuadre);
        barra.add(logeo);
        
        baseD.add(crearB);
        baseD.add(eliminarB);
        
        usuario.add(crearU);
        usuario.add(modificarU);
        
        venta.add(vender);
        
        cuadre.add(cuadreC);
        
        logeo.add(abrirS);
        logeo.add(cerrarS);
        
        setVisible(true);
        
        funcionInicial();
        
        
        
        crearB.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                crearBase();
            }
        });
        
        eliminarB.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                borrarBase();
            }
        });
        
        crearU.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                crearUsuario();
            }
        });
        
        modificarU.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                modificarUsuario();
            }
        });
        
        abrirS.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                loguearUsuario();
            }
        });
        
        cerrarS.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                cerrarSesionU();
            }
        });
        
    }
    
    public void funcionInicial() {
       
        if (inicio == false) {
        ConfiguracionInicial ci = new ConfiguracionInicial(null, true,inicio);
        ci.setSize(400,400);
        ci.setVisible(true);
         
        inicio = ci.valido;
            
        }
        
        
    }
    
    public void crearBase() {
        if (inicio == false) {
            funcionInicial();
        }
        
        CrearBaseUI cb = new CrearBaseUI(null,true,nombreBD);
        cb.setSize(400,400);
        cb.setVisible(true);
        if (cb != null) {
            nombreBD = cb.nombreBD;
        }
        
        
       
    }
    
    public void borrarBase() {
        if (inicio == false) {
            funcionInicial();
        }
        
        EliminarBase eb = new EliminarBase();
        eb.EliminarBD(nombreBD);
    }
    
    public void crearUsuario() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (nombreBD == "") {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
        } else {
            CrearUsuarioUI cu = new CrearUsuarioUI(null,true,cod,nombreBD);
            cu.setSize(400,400);
            cu.setVisible(true);
            if (cu.u != null) {

                usuarios.add(cu.u);
                cod = cod + 1;
            }
        }
        
        
    }
    
    public void modificarUsuario() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (nombreBD == "") {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
        } else {
            ModificarUsuarioUI mu = new ModificarUsuarioUI(null,true,nombreBD,usuarios);
            mu.setSize(400,400);
            mu.setVisible(true);
        }
        
       
        
    }
    
    public void loguearUsuario() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (nombreBD == "") {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
            in.setSize(200,200);
            in.setVisible(true);
        } else {
            
        LogueoUI lu = new LogueoUI(null,true,nombreBD);
        lu.setSize(400,400);
        lu.setVisible(true);
        if (lu.codigoVendedor != 999) {
            log = true;
            usuarioIniciado = lu.codigoVendedor;
        }
        }
        
    }
    
    public void cerrarSesionU () {
        log = false;
    }
    
    
    public static void main(String arg[]) {
        new ApuestasUI();
    }
    
}

