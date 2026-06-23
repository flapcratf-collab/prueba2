<%@page import="com.mycompany.prueba2.modelo.usuario"%>

<%
usuario u =
(usuario) request.getAttribute("usuario");
%>

<html>

<head>
<title>Editar Usuario</title>
</head>

<body>

<h2>Editar Usuario</h2>

<form action="usuarioservlet" method="post">

<input type="hidden"
       name="id"
       value="<%=u.getId()%>">

Usuario:

<input type="text"
       name="usuario"
       value="<%=u.getUsuario()%>">

<br><br>

Contraseña:

<input type="text"
       name="contraseña"
       value="<%=u.getContraseña()%>">

<br><br>

<input type="hidden"
       name="action"
       value="actualizar">

<input type="submit"
       value="Actualizar">

</form>

</body>

</html>