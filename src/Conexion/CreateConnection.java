
package Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.io.InputStream;
import java.util.Properties;


public class CreateConnection {
    
     public Connection getConnection() {
        Connection cn = null;
        try {
            Properties prop = new Properties();
            InputStream input = getClass().getResourceAsStream("db_config.properties");
            prop.load(input);

            String url      = prop.getProperty("db.url");
            String user     = prop.getProperty("db.user");
            String password = prop.getProperty("db.password");

            Class.forName("org.postgresql.Driver");
            cn = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa a la base de datos.");
        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
        return cn;
    }
    
}
