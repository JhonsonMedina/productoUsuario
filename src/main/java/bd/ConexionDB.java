package bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionDB {
    private static ConexionDB instancia;
    private Connection conexion;

    private ConexionDB() {
        try {
            Properties props = new Properties();
            props.load(ConexionDB.class.getClassLoader().getResourceAsStream("db.properties"));

            String url  = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.pass");
            String drv  = props.getProperty("db.driver");

            Class.forName(drv); // 1) Cargar driver
            this.conexion = DriverManager.getConnection(url, user, pass); // 2) Conectar
        } catch (Exception e) {
            throw new RuntimeException("Error inicializando ConexionDB", e);
        }
    }

    public static synchronized ConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    public Connection getConexion() {
        try {
            // Si la conexión se cerró por timeout, reabrir
            if (this.conexion == null || this.conexion.isClosed()) {
                instancia = new ConexionDB();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error verificando conexión", e);
        }
        return this.conexion;
    }
}

