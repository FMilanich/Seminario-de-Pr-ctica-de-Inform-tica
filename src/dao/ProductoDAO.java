
package dao;

import conexion.ConexionBD;
import java.sql.*;
import java.util.*;
import modelo.Producto;

// Gestiona las operaciones CRUD de productos
public class ProductoDAO {

    // Registra un nuevo producto en la base de datos
    public void insertar(Producto p) {

        String sql =
        "INSERT INTO productos(nombre,stock) VALUES(?,?)";

        try(Connection con = ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1,p.getNombre());
            ps.setInt(2,p.getStock());

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Actualiza el stock de un producto existente
    public void actualizarStock(int id,int stock) {

        String sql =
        "UPDATE productos SET stock=? WHERE id=?";

        try(Connection con = ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(1,stock);
            ps.setInt(2,id);

            ps.executeUpdate();

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Busca un producto por su nombre
    public Producto buscarPorNombre(String nombre) {

        String sql =
        "SELECT * FROM productos WHERE nombre=?";

        try(Connection con = ConexionBD.conectar();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setString(1,nombre);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("stock")
                );
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    // Obtiene el listado completo de productos
    public List<Producto> listar() {

        List<Producto> lista =
                new ArrayList<>();

        String sql = "SELECT * FROM productos";

        try(Connection con = ConexionBD.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()) {

                lista.add(
                        new Producto(
                                rs.getInt("id"),
                                rs.getString("nombre"),
                                rs.getInt("stock")
                        )
                );
            }

        } catch(Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }

    // Ordena los productos alfabéticamente y los muestra en pantalla
    public void ordenarPorNombre() {

        List<Producto> lista = listar();

        lista.sort(
                Comparator.comparing(
                        Producto::getNombre
                )
        );

        for(Producto p : lista) {

            System.out.println(
                    p.getNombre() +
                    " Stock:" +
                    p.getStock()
            );
        }
    }
}