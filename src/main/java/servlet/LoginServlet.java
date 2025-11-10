package servlet;

import dao.InterfazUsuario;
import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Usuarios;

import java.io.IOException;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {
    private final InterfazUsuario dao = new UsuarioDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");

        if (dao.validarCredenciales(login, password)) {
            Usuarios usuario = dao.obtenerUsuarioPorLogin(login);
            HttpSession session = req.getSession(true);
            session.setAttribute("usuarioLogueado", usuario);
            resp.sendRedirect(req.getContextPath() + "/profile.jsp");
        } else {
            resp.sendRedirect(req.getContextPath() + "/index.jsp?error=invalid_credentials");
        }
    }
}
