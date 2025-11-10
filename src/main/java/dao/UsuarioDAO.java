package dao;

import bd.ConexionDB;
import model.Usuarios;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO implements InterfazUsuario {

    @Override
    public int CrearUsuario(String nombre, String precio, String descripcion, String login, String password) {

        if (nombre == null || precio == null || descripcion == null || login == null || password == null) {
            throw new IllegalArgumentException("Los campos nombre, precio, descripcion, login y password no pueden ser nulos");
        }

        String sql = "INSERT INTO usuarios (nombre, precio, descripcion, login, password) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, precio);
            ps.setString(3, descripcion);
            ps.setString(4, login);
            ps.setString(5, password);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
            return 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting product", e);
        }
    }

    @Override
    public List<Usuarios> ObtenerTodos() {
        String sql = "SELECT id, nombre, precio, descripcion, login FROM usuarios ORDER BY id";
        List<Usuarios> lista = new ArrayList<>();
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Usuarios(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("precio"),
                        rs.getString("descripcion")

                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listing usuarios", e);
        }
        return lista;
    }

    @Override
    public boolean EliminarUsuario(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be greater than 0");
        }
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting usuarios", e);
        }
    }

    @Override
    public boolean validarCredenciales(String login, String password) {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE login = ? AND password = ?";
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error validating credentials", e);
        }
    }

    @Override
    public Usuarios obtenerUsuarioPorLogin(String login) {
        String sql = "SELECT id, nombre, precio, descripcion FROM usuarios WHERE login = ?";
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Usuarios(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("precio"),
                            rs.getString("descripcion")
 // si tu constructor soporta login
                    );
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error obtaining usuario by login", e);
        }
        return null;
    }
}
