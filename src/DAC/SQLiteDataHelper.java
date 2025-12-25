package DAC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLiteDataHelper {
    // Nombre de la base de datos que estará en el .gitignore
    private static final String DB_NAME = "asistencia_estudiantes.db";
    private static final String CONNECTION_STR = "jdbc:sqlite:" + DB_NAME;

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_STR);
    }

    /**
     * Este método crea la tabla si no existe. 
     * Se debe llamar al iniciar el programa.
     */
    public static void inicializarBaseDatos() {
        String sql = "CREATE TABLE IF NOT EXISTS ESTUDIANTES ("
                   + "ID_ESTUDIANTE INTEGER PRIMARY KEY AUTOINCREMENT, "
                   + "NOMBRE TEXT NOT NULL, "
                   + "ID_TARJETA TEXT NOT NULL UNIQUE"
                   + ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Base de datos verificada/creada correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al inicializar base de datos: " + e.getMessage());
        }
    }
}