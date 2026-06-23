<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>

<html>

<head>
    <title>Registrar Usuario</title>
</head>

<body>

<h2>Registrar Usuario</h2>

<form action="usuarioservlet" method="post">

Usuario:
<input type="text" name="usuario">

<br><br>

Contraseña:
<input type="password" name="contraseña">

<br><br>

<input type="submit" value="Guardar">

</form>

<a href="usuarioservlet">Ver usuarios</a>

</body>

</html>