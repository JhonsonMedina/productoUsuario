<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="model.Usuarios" %>
<%
    Usuarios usuarios = (Usuarios) session.getAttribute("usuarioLogueado");
    if (usuarios == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Perfil</title>
    <!-- Bootstrap 5 CSS desde CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-..." crossorigin="anonymous">
</head>
<body>
<div class="container py-5">
    <div class="card mx-auto" style="max-width: 700px;">
        <div class="card-body">
            <h1 class="card-title mb-3">Bienvenido, <span class="text-primary"><%= usuarios.getNombre() %></span></h1>
            <ul class="list-group list-group-flush mb-3">
                <li class="list-group-item"><strong>ID:</strong> <%= usuarios.getId() %></li>
                <li class="list-group-item"><strong>Precio:</strong> <%= usuarios.getPrecio() %></li>
                <li class="list-group-item"><strong>Descripción:</strong> <%= usuarios.getDescripcion() %></li>
            </ul>
            <form action="<%= request.getContextPath() %>/logout" method="post" class="d-flex">
                <button type="submit" class="btn btn-danger ">Cerrar sesión</button>
            </form>
        </div>
    </div>
</div>

<!-- Bootstrap 5 JS (opcional, para componentes interactivos) -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js" integrity="sha384-..." crossorigin="anonymous"></script>
</body>
</html>
