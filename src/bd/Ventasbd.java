
package bd;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.table.DefaultTableModel;

public class VentasBD extends Conexion {

    Connection c;

    public VentasBD(String nombre) {
        c = conectar(nombre);
    }

    public boolean guardarVenta(String fecha, String hora, String cliente,
            int codigoVendedor, DefaultTableModel modelo,
            int subtotal, int impuesto, int total) {

        String sql = "INSERT INTO venta(fecha,hora,cliente,codigo_usuario,subtotal,impuesto,total) VALUES(?,?,?,?,?,?,?)";

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
            Date fechaConvertida = formato.parse(fecha);

            java.sql.Date fechaSQL = new java.sql.Date(fechaConvertida.getTime());
            Time horaSQL = Time.valueOf(hora + ":00");

            c.setAutoCommit(false);

            PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setDate(1, fechaSQL);
            ps.setTime(2, horaSQL);
            ps.setString(3, cliente);
            ps.setInt(4, codigoVendedor);
            ps.setInt(5, subtotal);
            ps.setInt(6, impuesto);
            ps.setInt(7, total);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            int factura = 0;

            if (rs.next()) {
                factura = rs.getInt(1);
            }

            String sqlDetalle = "INSERT INTO detalle_venta(factura,numero,valor,impuesto) VALUES(?,?,?,?)";

            PreparedStatement psDetalle = c.prepareStatement(sqlDetalle);

            for (int i = 0; i < modelo.getRowCount(); i++) {

                psDetalle.setInt(1, factura);
                psDetalle.setString(2, modelo.getValueAt(i, 0).toString());
                psDetalle.setInt(3, Integer.parseInt(modelo.getValueAt(i, 1).toString()));
                psDetalle.setInt(4, Integer.parseInt(modelo.getValueAt(i, 2).toString()));

                psDetalle.executeUpdate();
            }

            c.commit();
            c.close();

            return true;

        } catch (Exception e) {

            try {
                c.rollback();
            } catch (Exception ex) {
                System.out.println("Error al cancelar la venta: " + ex);
            }

            System.out.println("Error al guardar venta: " + e);
            return false;
        }
    }
}

