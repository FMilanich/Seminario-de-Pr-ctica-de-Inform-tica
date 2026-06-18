package dao;

import conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Proveedor;

public class ProveedorDAO {

    public void insertar(Proveedor proveedor) {

        String sql =
        "INSERT INTO proveedores(nombre) VALUES(?)";

        try(Connection con = ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1, proveedor.getNombre());

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public List<Proveedor> listar() {

        List<Proveedor> lista =
                new ArrayList<>();

        String sql =
        "SELECT * FROM proveedores";

        try(Connection con = ConexionBD.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                lista.add(
                        new Proveedor(
                                rs.getInt("id"),
                                rs.getString("nombre")
                        )
                );
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }
}