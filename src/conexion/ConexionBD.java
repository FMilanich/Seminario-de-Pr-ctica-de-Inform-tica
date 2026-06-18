
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Gestiona la conexión JDBC con la base de datos MySQL
public class ConexionBD {

	

    private static final String URL =
            "jdbc:mariadb://localhost:3306/coala_stock";

    private static final String USER = "root";
    private static final String PASSWORD = "Mos6502+++";

    // Establece y devuelve una conexión activa a la base de datos
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}