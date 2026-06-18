package dao;

import conexion.ConexionBD;
import java.sql.*;

// Gestiona el registro y consulta de movimientos de stock
public class MovimientoDAO {

    // Registra un movimiento de ingreso asociado a un proveedor
    public void registrarIngreso(
            int productoId,
            int proveedorId,
            int cantidad) {

        String sql =
        "INSERT INTO movimientos(" +
        "tipo,producto_id,proveedor_id,cantidad)" +
        "VALUES('INGRESO',?,?,?)";

        try(Connection con =
                    ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(1,productoId);
            ps.setInt(2,proveedorId);
            ps.setInt(3,cantidad);

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Registra un movimiento de egreso asociado a un cliente
    public void registrarEgreso(
            int productoId,
            int clienteId,
            int cantidad) {

        String sql =
        "INSERT INTO movimientos(" +
        "tipo,producto_id,cliente_id,cantidad)" +
        "VALUES('EGRESO',?,?,?)";

        try(Connection con =
                    ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(1,productoId);
            ps.setInt(2,clienteId);
            ps.setInt(3,cantidad);

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Muestra todos los movimientos registrados
    public void listarMovimientos() {

        String sql =
        "SELECT * FROM movimientos";

        try(Connection con =
                    ConexionBD.conectar();
            Statement st =
                    con.createStatement();
            ResultSet rs =
                    st.executeQuery(sql)) {

            while(rs.next()) {

                System.out.println(
                        rs.getString("tipo") +
                        " Producto:" +
                        rs.getInt("producto_id") +
                        " Cantidad:" +
                        rs.getInt("cantidad")
                );
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}