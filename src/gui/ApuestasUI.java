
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
import premios.Ganadores;

import usuarios.Usuario;
import premios.Premio;

public class ApuestasUI extends JDialog {
    
    JMenuBar barra;
    JMenu baseD, usuario, venta, busqueda, cuadre, logeo, premios;
    JMenuItem crearB,eliminarB,crearU,modificarU,vender,busquef,busquen,cuadreC,abrirS,cerrarS, premio, premioMayor, resultados;;

    
    boolean log = false;
    int usuarioIniciado = -1;
    int cod = 0;
    int codF = 0;
    
    boolean inicio = false;
    String nombreBD = "";
    
    ArrayList <Usuario> usuarios = new ArrayList<Usuario>();
    ArrayList <Premio> premiosA = new ArrayList<Premio>();
    ArrayList <Ganadores> ganadores = new ArrayList<Ganadores>();
    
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
        busquef = new JMenuItem("Busqueda de Factura");
        busquen= new JMenuItem ("Buscqueda de Numero");
        
        
        cuadre = new JMenu("Cuadre caja");
        cuadreC = new JMenuItem("Cuadre");
        
        premios = new JMenu("Premios");
        premio = new JMenuItem("Premio");
        premioMayor = new JMenuItem("Premio Mayor");
        resultados = new JMenuItem("Resultados");
        
        
        logeo = new JMenu("Logeo");
        abrirS = new JMenuItem("Abrir sesion");
        cerrarS = new JMenuItem("Cerrar sesion");
        
        barra.add(baseD);
        barra.add(usuario);
        barra.add(venta);
        barra.add(busqueda);
        barra.add(cuadre);
        barra.add(logeo);
        barra.add(premios);
        
        baseD.add(crearB);
        baseD.add(eliminarB);
        
        usuario.add(crearU);
        usuario.add(modificarU);
        
        venta.add(vender);
        busqueda.add(busquef);
        busqueda.add(busquen);
        
        cuadre.add(cuadreC);
        
        logeo.add(abrirS);
        logeo.add(cerrarS);
    
        premios.add(premio);
        premios.add(premioMayor);
        premios.add(resultados);
        
        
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
        
         
        vender.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirVentas();
            }
        });
        
        
        busquef.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirBuscarFactura();
            }
        });
        
        
        busquen.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirBuscarNumero();
            }
        });
        
        
        cuadreC.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirCuadreCaja();
            }
        });
        
        
        premio.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirPremio();
            }
        });
        
        
        premioMayor.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirPremioMayor();
            }
        });
        
        resultados.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e) {
                abrirResultados();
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
        
        if (nombreBD.equals("")) {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
            in.setSize(300,200);
            in.setVisible(true);
           
            
        } else {
            EliminarBase eb = new EliminarBase();
            eb.EliminarBD(nombreBD);
            Informacion in = new Informacion(null,true,"La base de datos fue eliminada :(");
            in.setSize(300,200);
            in.setVisible(true);
        }
          
    }
    
    public void crearUsuario() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (nombreBD.equals("")) {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
            in.setSize(300,200);
            in.setVisible(true);
        } else {
            CrearUsuarioUI cu = new CrearUsuarioUI(null,true,cod,nombreBD);
            cu.setSize(400,400);
            cu.setVisible(true);
            if (cu.u != null) {
                usuarios.add(cu.u);
                cod = cu.u.getCodigo() + 1;
            }
        }
        
        
    }
    
    public void modificarUsuario() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (nombreBD.equals("")) {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
            in.setSize(300,200);
            in.setVisible(true);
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
        
        if (nombreBD.equals("")) {
            Informacion in = new Informacion(null,true,"Primero debe crear la base de datos :)");
            in.setSize(200,200);
            in.setVisible(true);
        } else {
            
        LogueoUI lu = new LogueoUI(null,true,nombreBD);
        lu.setSize(400,400);
        lu.setVisible(true);
        if (lu.codigoVendedor != -1) {
            log = true;
            usuarioIniciado = lu.codigoVendedor;
        }
        }
        
    }
    
   
    public void abrirVentas() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        VentaUI v = new VentaUI(this,true,usuarioIniciado,nombreBD);
        v.setSize(500,500);
        v.setVisible(true);
    }
    
    
    public void abrirBuscarFactura() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        BuscarFacturaUI bf = new BuscarFacturaUI(this,true,nombreBD);
        bf.setSize(500,400);
        bf.setVisible(true);
    }
    
    
    public void abrirBuscarNumero() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        BuscarNumeroUI bn = new BuscarNumeroUI(this,true,nombreBD);
        bn.setSize(500,400);
        bn.setVisible(true);
    }
    
    
    public void abrirCuadreCaja() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        CuadreCajaUI cc = new CuadreCajaUI(this,true,nombreBD);
        cc.setSize(400,300);
        cc.setVisible(true);
    }
    
   
    public void abrirPremio() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        PremioUI pr = new PremioUI(nombreBD);
        pr.setSize(350,300);
        pr.setVisible(true);
        
        if (pr.p != null) {

                premiosA.add(pr.p);
                
        }
        
    }
    
    
    public void abrirPremioMayor() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion.");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        PremioMayorUI pm = new PremioMayorUI(null,true,nombreBD);
        
        pm.setSize(400,450);
        pm.setVisible(true);
        
        if (pm.ganador != null) {

            ganadores.add(pm.ganador);
                
            }
        
    }
    
    public void cerrarSesionU () {
        log = false;
    }
    
        public void abrirResultados() {
        
        if (inicio == false) {
            funcionInicial();
        }
        
        if (log == false) {
            Informacion in = new Informacion(null,true,"Primero debe abrir sesion. ");
            in.setSize(250,200);
            in.setVisible(true);
            return;
        }
        
        new ResultadosUI(null,true,nombreBD);
    }
    
    
    public static void main(String arg[]) {
        new ApuestasUI();
    }
    
}

