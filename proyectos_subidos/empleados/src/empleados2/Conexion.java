package empleados2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Gestiona la conexión JDBC y operaciones CRUD con MySQL (phpMyAdmin / XAMPP).
 *
 * @author jorda
 */
public final class Conexion {

    private static final Logger LOGGER = Logger.getLogger(Conexion.class.getName());

    private static final String HOST = "localhost";
    private static final String PUERTO = "3306";
    private static final String BASE_DATOS = "empleados_db";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    private static final int TIMEOUT_SEGUNDOS = 5;

    private static final String PARAMETROS = "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String URL_SERVIDOR = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + PARAMETROS;
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BASE_DATOS + PARAMETROS;

    private Conexion() {
        // Clase utilitaria; no debe instanciarse.
    }

    /**
     * Crea y devuelve una nueva conexión activa con la base de datos MySQL.
     *
     * @return instancia de {@link Connection}, o {@code null} si ocurre un error.
     */
    public static Connection conectar() {
        return abrirConexion(URL);
    }

    private static Connection abrirConexion(String url) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            DriverManager.setLoginTimeout(TIMEOUT_SEGUNDOS);
            return DriverManager.getConnection(url, USUARIO, CONTRASENA);
        } catch (ClassNotFoundException ex) {
            LOGGER.log(Level.SEVERE,
                    "No se encontró el driver JDBC de MySQL (agrega mysql-connector-j al Classpath del proyecto).",
                    ex);
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE,
                    "Error al conectar con MySQL en " + HOST + ":" + PUERTO,
                    ex);
        }
        return null;
    }

    /**
     * Cierra de forma segura una conexión abierta.
     *
     * @param conexion conexión a cerrar (puede ser {@code null}).
     */
    public static void cerrar(Connection conexion) {
        if (conexion == null) {
            return;
        }
        try {
            if (!conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "Error al cerrar la conexión con MySQL.", ex);
        }
    }

    /**
     * Verifica si es posible conectarse a la base de datos.
     *
     * @return {@code true} si la conexión es válida; {@code false} en caso contrario.
     */
    public static boolean probarConexion() {
        try (Connection conn = conectar()) {
            return conn != null && conn.isValid(TIMEOUT_SEGUNDOS);
        } catch (SQLException ex) {
            LOGGER.log(Level.WARNING, "La validación de la conexión falló.", ex);
            return false;
        }
    }

    /**
     * Crea la base de datos y la tabla {@code empleados} si aún no existen.
     */
    public static void inicializarTabla() {
        String sqlCrearBD = "CREATE DATABASE IF NOT EXISTS `" + BASE_DATOS + "` "
                + "CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS `empleados` ("
                + "`id` INT NOT NULL AUTO_INCREMENT, "
                + "`nombre` VARCHAR(120) NOT NULL, "
                + "`documento` VARCHAR(40) NOT NULL, "
                + "`cargo` VARCHAR(80) NOT NULL, "
                + "`area` VARCHAR(80) NOT NULL, "
                + "`salario` DECIMAL(12, 2) NOT NULL, "
                + "`fecha_ingreso` VARCHAR(20) NOT NULL, "
                + "`fecha_registro` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, "
                + "PRIMARY KEY (`id`), "
                + "UNIQUE KEY `uk_empleados_documento` (`documento`)"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci";

        try (Connection connServidor = abrirConexion(URL_SERVIDOR)) {
            if (connServidor != null) {
                try (Statement st = connServidor.createStatement()) {
                    st.executeUpdate(sqlCrearBD);
                }
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al crear/verificar la base de datos " + BASE_DATOS, ex);
        }

        try (Connection conn = conectar()) {
            if (conn != null) {
                try (Statement st = conn.createStatement()) {
                    st.executeUpdate(sqlCrearTabla);
                }
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al crear/verificar la tabla empleados.", ex);
        }
    }

    /**
     * Obtiene todos los empleados almacenados para mostrarlos en la tabla.
     *
     * @return lista de filas {@code {nombre, documento, cargo, area, salario}}.
     */
    public static List<Object[]> listarEmpleados() {
        List<Object[]> filas = new ArrayList<>();
        String sql = "SELECT nombre, documento, cargo, area, salario FROM empleados ORDER BY id ASC";

        try (Connection conn = conectar()) {
            if (conn == null) {
                return filas;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    filas.add(new Object[]{
                        rs.getString("nombre"),
                        rs.getString("documento"),
                        rs.getString("cargo"),
                        rs.getString("area"),
                        rs.getDouble("salario")
                    });
                }
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al listar empleados desde MySQL.", ex);
        }
        return filas;
    }

    /**
     * Inserta un nuevo empleado en la base de datos.
     *
     * @return {@code true} si se insertó correctamente; {@code false} si ocurrió un error.
     */
    public static boolean insertarEmpleado(String nombre, String documento, String cargo,
            String area, double salario, String fechaIngreso) {
        String sql = "INSERT INTO empleados (nombre, documento, cargo, area, salario, fecha_ingreso) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = conectar()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setString(2, documento);
                ps.setString(3, cargo);
                ps.setString(4, area);
                ps.setDouble(5, salario);
                ps.setString(6, fechaIngreso);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al insertar empleado en MySQL.", ex);
            return false;
        }
    }

    /**
     * Elimina un empleado de la base de datos por nombre y documento.
     *
     * @return {@code true} si se eliminó al menos un registro.
     */
    public static boolean eliminarEmpleado(String nombre, String documento) {
        String sql = "DELETE FROM empleados WHERE nombre = ? AND documento = ?";

        try (Connection conn = conectar()) {
            if (conn == null) {
                return false;
            }
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setString(2, documento);
                return ps.executeUpdate() > 0;
            }
        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al eliminar empleado en MySQL.", ex);
            return false;
        }
    }

    /**
     * Prueba rápida de conexión desde consola.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        if (probarConexion()) {
            System.out.println("Conexión establecida correctamente con phpMyAdmin/MySQL.");
        } else {
            System.err.println("No se pudo establecer la conexión. Verifica que MySQL esté iniciado y el driver agregado al proyecto.");
        }
    }
}
