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
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@WebServlet({ "/cursos/form"})
public class CourseFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection connection = (Connection) req.getAttribute("connection");
        ICourseService courseService = new CoursesService(connection);

        long id;

        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0L;
        }

        Courses course = new Courses();
        if (id > 0) {
            Optional<Courses> courses = courseService.byId(id);

            if (courses.isPresent()) {
                course = courses.get();
            }
        }
        req.setAttribute("curso", course);
        req.setAttribute("titulo", id > 0 ? "Editar el curso" : "Crear curso" );
        getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Connection connection = (Connection) req.getAttribute("connection");
        ICourseService courseService = new CoursesService(connection);
        String nombre = req.getParameter("nombre");
        String desc = req.getParameter("descripcion");
        String instructor = req.getParameter("instructor");

        double duracion;

        try {
            duracion = Double.parseDouble(req.getParameter("duracion"));
        } catch (NumberFormatException e) {
            duracion = 0;
        }

        Map<String, String> errores = new HashMap<>();

        if (nombre.isBlank()) {
            errores.put("nombre", "el nombre no debe de estar vacío");
        }
        if (desc.isBlank()) {
            errores.put("descripcion", "La descripción es obligatoria");
        }
        if (instructor.isBlank()) {
            errores.put("instructor", "Este campo no debe de ir vacío");
        }

        if (duracion == 0 ) {
            errores.put("duracion", "la duracion debe estar en el campo");
        }

        long id;

        try {
            id = Long.parseLong(req.getParameter("id"));
        } catch (NumberFormatException e) {
            id = 0;
        }

        Courses courses = new Courses();
        courses.setId(id);
        courses.setName(nombre);
        courses.setDescription(desc);
        courses.setInstructor(instructor);
        courses.setDuration(duracion);

        if (errores.isEmpty()) {
            courseService.save(courses);
            resp.sendRedirect(req.getContextPath() + "/cursos");
        } else {
            req.setAttribute("errores", errores);
            req.setAttribute("curso", courses);
            req.setAttribute("titulo", id > 0 ? "Editar el curso" : "Crear el curso");
            getServletContext().getRequestDispatcher("/form.jsp").forward(req, resp);
        }

    }
}
