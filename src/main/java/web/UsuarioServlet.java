package web;
import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Usuarios;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "UsuarioServlet", urlPatterns = {"/usuarios"})
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Usuarios> usuarios = dao.ObtenerTodos(); // Cambiar a ObtenerTodos()
        req.setAttribute("usuarios", usuarios);
        req.getRequestDispatcher("/usuarios.jsp").forward(req, resp);
    }

    // Método para insertar o eliminar producto según la acción enviada desde el cliente
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");

        if ("agregar".equals(action)) {
            String nombre = req.getParameter("nombre");
            String precio = req.getParameter("precio");
            String descripcion = req.getParameter("descripcion");
            String login = req.getParameter("login");
            String password = req.getParameter("password");

            if (nombre != null && !nombre.isBlank()
                    && precio != null && !precio.isBlank()
                    && descripcion != null && !descripcion.isBlank()
                    && login != null && !login.isBlank()
                    && password != null && !password.isBlank()) {
                dao.CrearUsuario(nombre, precio, descripcion, login, password); // CrearProducto()
            }
            resp.sendRedirect(req.getContextPath() + "/usuarios"); // Recarga lista

        } else if ("eliminar".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.EliminarUsuario(id); // EliminarProducto()
            resp.sendRedirect(req.getContextPath() + "/usuarios"); // Redirige a la lista
        } else {
            // Aquí puedes manejar otras acciones si las tienes
            resp.sendRedirect(req.getContextPath() + "/usuarios");
        }

    }
}

