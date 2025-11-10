<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Usuarios" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de usuarios</title>
    <!-- Bootstrap 5 CSS desde CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"
          integrity="sha384-..." crossorigin="anonymous">
</head>
<body>
<div class="container my-4">
    <h2 class="mb-4">Lista de usuarios</h2>

    <p><a href="index.jsp" class="btn btn-secondary mb-3">Volver</a></p>

    <%
        List<Usuarios> usuarios = (List<Usuarios>) request.getAttribute("usuarios");
        if (usuarios == null || usuarios.isEmpty()) {
    %>
    <div class="alert alert-info" role="alert">
        No hay usuarios.
    </div>
    <%
        } else {
    %>
    <div class="table-responsive">
        <table class="table table-bordered table-striped align-middle">
            <thead class="table-light">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Precio</th>
                <th>Descripción</th>
                <th>Acciones</th>
            </tr>
            </thead>
            <tbody>
            <%
                for (Usuarios u : usuarios) {
            %>
            <tr>
                <td><%= u.getId() %></td>
                <td><%= u.getNombre() %></td>
                <td><%= u.getPrecio() %></td>
                <td><%= u.getDescripcion() %></td>
                <td>
                    <form action="usuarios" method="post" class="d-inline">
                        <input type="hidden" name="id" value="<%= u.getId() %>"/>
                        <input type="hidden" name="action" value="eliminar"/>
                        <input type="submit" class="btn btn-sm btn-danger" value="Eliminar"
                               onclick="return confirm('¿Está seguro de que desea eliminar este producto?');"/>
                    </form>
                </td>
            </tr>
            <%
                }
            %>
            </tbody>
        </table>
    </div>
    <%
        } // cierre else
    %>
</div>

<!-- Bootstrap 5 JS (opcional, para componentes interactivos) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js" integrity="sha384-..." crossorigin="anonymous"></script>
</body>
</html>
