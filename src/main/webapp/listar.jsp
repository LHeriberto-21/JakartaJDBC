<%@page contentType="UTF-8" import="java.util.*, org.heriberto.app.models.*"%>
<%
List<Courses> cursos = (List<Courses>) request.getAttribute("cursos");
String titulo = (String) request.getAttribute("titulo");
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title><%=titulo%></title>
    </head>
    <body>
        <h1><%=titulo%></h1>
        <p><a href="<%=request.getContextPath()%>/cursos/form">crear [+]</a></p>
        <form action="<%=request.getContextPath()%>/cursos/buscar" method="post">
            <input type="text" name="nombre">
            <input type="submit" value="Buscar">
        </form>
        <table>
            <tr>
                <th>id</th>
                <th>nombre</th>
                <th>instructor</th>
                <th>duracion</th>
                <th>editar</th>
                <th>eliminar</th>
            </tr>
            <% for(Courses c: cursos){%>
            <tr>
                <td><%=c.getId()%></td>
                <td><%=c.getName()%></td>
                <td><%=c.getInstructor()%></td>
                <td><%=c.getDuration()%></td>
                <td><a href="<%=request.getContextPath()%>/cursos/form?id=<%=c.getId()%>">editar</a></td>

                <td>
                    <a onclick="return confirm('esta seguro que desea eliminar?');"
                       href="<%=request.getContextPath()%>/cursos/eliminar?id=<%=c.getId()%>"
                   >
                        eliminar
                   </a>
                </td>
            </tr>
            <%}%>
        </table>
    </body>
</html>