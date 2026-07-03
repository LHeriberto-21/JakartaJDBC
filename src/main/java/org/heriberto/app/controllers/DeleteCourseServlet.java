package org.heriberto.app.controllers;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.heriberto.app.models.Courses;
import org.heriberto.app.service.implementations.CoursesService;
import org.heriberto.app.service.interfaces.ICourseService;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

@WebServlet({"/cursos/eliminar"})
public class DeleteCourseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws  IOException {
        Connection connection = (Connection) req.getAttribute("connection");
        ICourseService courseService = new CoursesService(connection);

        long id;
        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }

        if (id > 0) {
            Optional<Courses> courses = courseService.byId(id);
            if (courses.isPresent()) {
                courseService.delete(id);
                resp.sendRedirect(req.getContextPath() + "/cursos");
            } else {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "No existe el curso");
            }
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Debe de haber algún parámetro en la url del curso, es nulo");
        }
    }
}
