package bd;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VentasBD extends Conexion {

    Connection c;

    public VentasBD(String nombre) {
        c = conectar(nombre);
    }

    
    public int iniciarVenta(String fecha, String hora, String cliente, int codigoVendedor) {

        String sql = "INSERT INTO venta(fecha,hora,cliente,codigo_usuario,subtotal,impuesto,total) " + "VALUES(?,?,?,?,0,0,0)";

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
            Date fechaConvertida = formato.parse(fecha);
            java.sql.Date fechaSQL = new java.sql.Date(fechaConvertida.getTime());
            Time horaSQL = Time.valueOf(hora + ":00");

            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setDate(1, fechaSQL);
            ps.setTime(2, horaSQL);
            ps.setString(3, cliente);
            ps.setInt(4, codigoVendedor);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Error al crear factura: " + e);
        }

        return 0;
    }

    public int agregarDetalle(int factura, String numero,int valor, int impuesto) {

        String sql = "INSERT INTO detalle_venta(factura,numero,valor,impuesto) " + "VALUES(?,?,?,?)";

        try {
            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, factura);
            ps.setString(2, numero);
            ps.setInt(3, valor);
            ps.setInt(4, impuesto);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            System.out.println("Error al agregar numero: " + e);
        }

        return 0;
    }

    public double buscarImpuesto(int cifras) {

        String sql = "SELECT impuesto FROM premio_peso WHERE cifras=?";

        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, cifras);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("impuesto");
            }

        } catch (Exception e) {
            System.out.println("Error al buscar impuesto: " + e);
        }

        return 0;
    }

   
    public boolean eliminarDetalle(int id) {

        String sql = "DELETE FROM detalle_venta WHERE id=?";

        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, id);

            int resultado = ps.executeUpdate();

            return resultado > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar numero: " + e);
            return false;
        }
    }

   
    public boolean actualizarTotales(int factura, int subtotal,
            int impuesto, int total) {

        String sql = "UPDATE venta SET subtotal=?, impuesto=?, total=? " + "WHERE factura=?";

        try {
            PreparedStatement ps = c.prepareStatement(sql);

            ps.setInt(1, subtotal);
            ps.setInt(2, impuesto);
            ps.setInt(3, total);
            ps.setInt(4, factura);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar totales: " + e);
            return false;
        }
    }

    
    public void cancelarVenta(int factura) {

        String sql = "DELETE FROM venta WHERE factura=?";

        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setInt(1, factura);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error al cancelar factura: " + e);
        }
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