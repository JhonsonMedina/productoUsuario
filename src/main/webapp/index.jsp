
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
      <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-..." crossorigin="anonymous">
</head>
<body>
<div class="login-container text-center">
    <h2>Iniciar sesión</h2>

    <%
        String error = request.getParameter("error");
        if ("invalid_credentials".equals(error)) {
    %>
        <div class="error">Credenciales inválidas. Por favor, intenta de nuevo.</div>
    <%
        }
    %>

   <form action="<%= request.getContextPath() %>/login" method="post">
       <div class="mb-3">
           <label for="login" class="form-label">Login</label>
           <input type="text" class="form-control" id="login" name="login" required>
           <div class="invalid-feedback">
               Por favor ingresa tu usuario o correo.
           </div>
       </div>

       <div class="mb-3">
           <label for="password" class="form-label">Contraseña</label>
           <input type="password" class="form-control" id="password" name="password" required>
           <div class="invalid-feedback">
               Por favor ingresa la contraseña.
           </div>
       </div>

       <div class="d-grid">
           <button type="submit" class="btn btn-primary">Entrar</button>
       </div>
   </form>

    <div style="text-align: center; margin-top: 10px;" class="bg-primary">
        <a href="<%= request.getContextPath() %>/usuarios" class="text-white">Lista de usuarios</a>
         <a href="<%= request.getContextPath() %>/registro.jsp" class="text-white">Registro</a>
    </div>
</div>
</body>
</html>


