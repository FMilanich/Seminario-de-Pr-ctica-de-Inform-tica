package dao;

import conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;

// Gestiona las operaciones de persistencia de clientes
public class ClienteDAO {

    // Inserta un cliente en la base de datos
    public void insertar(Cliente cliente) {

        String sql =
        "INSERT INTO clientes(nombre) VALUES(?)";

        try(Connection con = ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Obtiene todos los clientes registrados
    public List<Cliente> listar() {

        List<Cliente> clientes =
                new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try(Connection con = ConexionBD.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                clientes.add(
                        new Cliente(
                                rs.getInt("id"),
                                rs.getString("nombre")
                        )
                );
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }

        return clientes;
    }
}