<%@page import="java.util.List"%>
<%@page import="com.mycompany.prueba2.modelo.usuario"%>

<html>

<head>
<title>Usuarios</title>
</head>

<body>

<h2>Listado de Usuarios</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Usuario</th>
<th>Contraseña</th>
<th>Eliminar</th>
<th>Editar</th>
</tr>

<%
List<usuario> lista =
(List<usuario>)request.getAttribute("lista");

for(usuario u : lista){
%>


<tr>

<td><%=u.getId()%></td>
<td><%=u.getUsuario()%></td>
<td><%=u.getContraseña()%></td>
<td>
    <a href="usuarioservlet?action=eliminar&id=<%=u.getId()%>">
        Eliminar
    </a>
</td>
<td>
    <a href="usuarioservlet?action=editar&id=<%=u.getId()%>">
        Editar
    </a>
</td>
</tr>


<%
}
%>

</table>

<br>

<a href="index.jsp">Volver</a>

</body>

</html>