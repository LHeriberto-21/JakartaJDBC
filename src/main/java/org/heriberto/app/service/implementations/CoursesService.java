package org.heriberto.app.service.implementations;

import org.heriberto.app.exceptions.ServiceJdbcException;
import org.heriberto.app.models.Courses;
import org.heriberto.app.repositories.implementations.CoursesRepository;
import org.heriberto.app.repositories.interfaces.Repository;
import org.heriberto.app.service.interfaces.ICourseService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class CoursesService implements ICourseService {

    private Repository<Courses> coursesRepository;

    public CoursesService(Connection connection) {
        this.coursesRepository = new CoursesRepository(connection);
    }

    @Override
    public List<Courses> findAll()  {
        try {
            return coursesRepository.getAll();
        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public List<Courses> getName(String name) {
        try {
            return coursesRepository.byName(name);
        } catch (SQLException e) {
            throw new ServiceJdbcException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public Courses byId(Long id) {
        try {
            return coursesRepository.byId(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(Courses courses) {
        try {
            coursesRepository.save(courses);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Long id) {
        try {
            coursesRepository.deleteById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
