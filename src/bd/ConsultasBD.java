
package bd;
import java.util.ArrayList;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ConsultasBD extends Conexion {

    Connection c;

    public ConsultasBD(String nombre) {
        c = conectar(nombre);
    }

    public String buscarFactura(int factura) {

        String sql = "SELECT v.factura, v.fecha, v.hora, v.cliente, "
                + "v.codigo_usuario, v.subtotal, v.impuesto, v.total, "
                + "d.numero, d.valor, d.impuesto AS impuesto_detalle "
                + "FROM venta v "
                + "LEFT JOIN detalle_venta d ON v.factura = d.factura "
                + "WHERE v.factura = ?";

        String resultado = "";

        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, factura);

            ResultSet rs = ps.executeQuery();

            boolean encontrado = false;

            while (rs.next()) {

                if (encontrado == false) {

                    resultado = "FACTURA: " + rs.getInt("factura") + "\n";
                    resultado += "Fecha: " + rs.getDate("fecha") + "\n";
                    resultado += "Hora: " + rs.getTime("hora") + "\n";
                    resultado += "Cliente: " + rs.getString("cliente") + "\n";
                    resultado += "Codigo vendedor: " + rs.getInt("codigo_usuario") + "\n";
                    resultado += "Subtotal: " + rs.getDouble("subtotal") + "\n";
                    resultado += "Impuesto: " + rs.getDouble("impuesto") + "\n";
                    resultado += "Total: " + rs.getDouble("total") + "\n";

                    resultado += "\nNUMEROS VENDIDOS\n";
                    resultado += "Numero       Valor       Impuesto\n";

                    encontrado = true;
                }

                String numero = rs.getString("numero");

                if (numero != null) {
                    resultado += numero + "           "
                            + rs.getDouble("valor") + "           "
                            + rs.getDouble("impuesto_detalle") + "\n";
                }
            }

            if (encontrado == false) {
                resultado = "No se encontro la factura " + factura + ".";
            }

        } catch (Exception e) {
            System.out.println("Error al buscar factura: " + e);
            resultado = "Ocurrio un error al buscar la factura.";
        }

        return resultado;
    }

    public String buscarNumero(String numero, String fecha) {

        String sql = "SELECT fecha, numero FROM premio_mayor "
                + "WHERE fecha = ? AND numero = ?";

        String resultado = "";

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
            formato.setLenient(false);

            Date fechaConvertida = formato.parse(fecha);
            java.sql.Date fechaSQL = new java.sql.Date(fechaConvertida.getTime());

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setDate(1, fechaSQL);
            ps.setString(2, numero);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                resultado = "NUMERO GANADOR ENCONTRADO\n\n";
                resultado += "Fecha: " + rs.getDate("fecha") + "\n";
                resultado += "Numero ganador: " + rs.getString("numero");
            } else {
                resultado = "No se encontro ese numero ganador para la fecha indicada.";
            }

        } catch (Exception e) {
            System.out.println("Error al buscar numero ganador: " + e);
            resultado = "Ocurrio un error al consultar el numero ganador.";
        }

        return resultado;
    }
    
    public ArrayList<String> obtenerVendedores() {

    ArrayList<String> vendedores = new ArrayList<String>();

    String sql = "SELECT codigo, nombre, apellidos FROM usuario ORDER BY nombre";

    try {
        PreparedStatement ps = c.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String vendedor = rs.getInt("codigo") + " - "
                    + rs.getString("nombre") + " "
                    + rs.getString("apellidos");

            vendedores.add(vendedor);
        }

    } catch (Exception e) {
        System.out.println("Error al consultar vendedores: " + e);
    }

    return vendedores;
}

public String[] buscarCuadreVendedor(String fecha, int codigo) {

    String sql = "SELECT COUNT(*) AS cantidad, "
            + "COALESCE(SUM(total),0) AS total "
            + "FROM venta WHERE fecha=? AND codigo_usuario=?";

    String[] datos = {"0", "0"};

    try {
        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
        formato.setLenient(false);

        Date fechaConvertida = formato.parse(fecha);
        java.sql.Date fechaSQL = new java.sql.Date(fechaConvertida.getTime());

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setDate(1, fechaSQL);
        ps.setInt(2, codigo);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            datos[0] = rs.getString("cantidad");
            datos[1] = rs.getString("total");
        }

    } catch (Exception e) {
        System.out.println("Error al buscar cuadre del vendedor: " + e);
        datos[0] = "Error";
        datos[1] = "Error";
    }

    return datos;
}

public String[] buscarCuadreTodos(String fecha) {

    String sql = "SELECT COUNT(*) AS cantidad, "
            + "COALESCE(SUM(total),0) AS total "
            + "FROM venta WHERE fecha=?";

    String[] datos = {"0", "0"};

    try {
        SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
        formato.setLenient(false);

        Date fechaConvertida = formato.parse(fecha);
        java.sql.Date fechaSQL = new java.sql.Date(fechaConvertida.getTime());

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setDate(1, fechaSQL);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            datos[0] = rs.getString("cantidad");
            datos[1] = rs.getString("total");
        }

    } catch (Exception e) {
        System.out.println("Error al buscar cuadre general: " + e);
        datos[0] = "Error";
        datos[1] = "Error";
    }

    return datos;
}
    public void cerrarConexion() {

        try {
            if (c != null && !c.isClosed()) {
                c.close();
            }

        } catch (Exception e) {
            System.out.println("Error al cerrar conexion: " + e);
        }
    }
}
