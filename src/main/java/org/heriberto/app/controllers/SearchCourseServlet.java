package org.heriberto.app.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.heriberto.app.models.Courses;
import org.heriberto.app.service.implementations.CoursesService;
import org.heriberto.app.service.interfaces.ICourseService;

import java.io.IOException;
import java.sql.Connection;
import java.util.List;

@WebServlet({ "/cursos/buscar"})
public class SearchCourseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection connection = (Connection) req.getAttribute("connection");
        ICourseService courseService = new CoursesService(connection);
        String username = req.getParameter("nombre");

        List<Courses> courses = courseService.getName(username);

        req.setAttribute("titulo", "Tarea 9: Filtrado de curso");
        req.setAttribute("cursos", courses);
        getServletContext().getRequestDispatcher("/listar.jsp").forward(req, resp);
    }
}
