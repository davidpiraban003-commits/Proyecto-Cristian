import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {



    // Datos de conexión — ajusta si tu MySQL usa otro puerto o password
    private static final String URL      = "jdbc:mysql://localhost:3306/don_aparato";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = "";   // Cambia si tienes contraseña

    // Devuelve una conexión abierta
    public static Connection conectar() {
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: No se encontró el driver JDBC.");
            System.err.println("Verifica que agregaste el .jar al Build Path.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("ERROR: No se pudo conectar a la base de datos.");
            System.err.println("Verifica que MySQL esté corriendo y los datos sean correctos.");
            e.printStackTrace();
        }
        return null;
    }
}



