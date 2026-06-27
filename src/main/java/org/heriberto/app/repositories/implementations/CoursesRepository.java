package org.heriberto.app.repositories.implementations;

import org.heriberto.app.models.Courses;
import org.heriberto.app.repositories.interfaces.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoursesRepository implements Repository<Courses> {

    private final Connection connection;

    public CoursesRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public List<Courses> getAll() throws SQLException {
        List<Courses> courses = new ArrayList<>();
        String query = "select * from cursos as c";

        try (
                Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(query);
        ) {

            while (rs.next()) {
                Courses c = querySelector(rs);
                courses.add(c);
            }
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
        return courses;
    }

    @Override
    public Courses byId(Long id) throws SQLException {
        Courses courses = null;
        String query = "select * from cursos where id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    courses = querySelector(rs);
                }
            }
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }
        return courses;
    }

    @Override
    public List<Courses> byName(String name) throws SQLException {
        List<Courses> courses = new ArrayList<>();

        String query = "select * from cursos as c where c.nombre like ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                 while (rs.next()) {
                     courses.add(querySelector(rs));
                 }
            }
        }
        return courses;
    }

    @Override
    public void save(Courses courses) throws SQLException {

        String query;
        if (courses.getId() != null && courses.getId() > 0) {
            query = "update cursos set nombre=?, descripcion=?, instructor=?, duracion=? where id=?";
        } else {
            query = "insert into cursos(nombre, descripcion, instructor, duracion) values(?, ?, ?, ?)";
        }

        try (PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setString(1, courses.getName());
            ps.setString(2, courses.getDescription());
            ps.setString(3, courses.getInstructor());
            ps.setDouble(4, courses.getDuration());

            if (courses.getId() != null && courses.getId() > 0) {
                ps.setLong(5, courses.getId());
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e.getCause());
        }
    }

    @Override
    public void deleteById(Long id) throws SQLException {

        String query = "delete from cursos where id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            if (id != null) {
                ps.setLong(1, id);
            } else {
                System.out.println("Es nulo, pay");
            }
        }
    }

    private Courses querySelector(ResultSet rs) throws SQLException {
        Courses courses = new Courses();
        courses.setId(rs.getLong("id"));
        courses.setName(rs.getString("nombre"));
        courses.setDescription(rs.getString("descripcion"));
        courses.setInstructor(rs.getString("instructor"));
        courses.setDuration(rs.getDouble("duracion"));
        return courses;
    }
}
