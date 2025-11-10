package dao;

import model.Usuarios;
import java.util.List;

public interface InterfazUsuario {
    int CrearUsuario(String nombre, String precio, String descripcion, String login, String password);
    List<Usuarios> ObtenerTodos();
    boolean EliminarUsuario(int id);

    boolean validarCredenciales(String login, String password);
    Usuarios obtenerUsuarioPorLogin(String login);
}
