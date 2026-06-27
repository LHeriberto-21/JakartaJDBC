<%@page contentType="UTF-8" import="java.util.*, org.heriberto.app.models.*"%>
<%
List<Courses> coursesList = (List<Courses>) request.getAttribute("cursos");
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
    </tr>
    <% for(Courses c: coursesList){%>
    <tr>
      <td><%=c.getId()%></td>
      <td><%=c.getName()%></td>
      <td><%=c.getInstructor()%></td>
      <td><%=c.getDuration()%></td>
    </tr>
    <%}%>
  </table>
  </body>
  </html>