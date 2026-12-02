package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Acceso a la base de datos local (SQLite). Se mantiene separado de la GUI. */
public class ConexionBD {

    private static final String URL = "jdbc:sqlite:cafeteria.db";

    /**
     * Intenta conectar y ejecutar una consulta simple.
     * try-with-resources garantiza el cierre automático de Connection, Statement y ResultSet.
     *
     * @return mensaje para mostrar en el JTextArea (éxito o error)
     */
    public static String probarConexion() {
        try (Connection conexion = DriverManager.getConnection(URL);
             Statement sentencia = conexion.createStatement();
             ResultSet rs = sentencia.executeQuery("SELECT 1")) {

            if (rs.next()) {
                return "[OK] Conexión exitosa a la base de datos local: " + URL;
            }
            return "[ERROR] La consulta de prueba no devolvió resultados.";

        } catch (SQLException e) {
            return "[ERROR] No se pudo conectar a la base de datos (" + URL + ").\n"
                 + "        Detalle: " + e.getMessage() + "\n"
                 + "        Verifique que el driver JDBC de SQLite esté en el classpath.";
        }
    }
}
