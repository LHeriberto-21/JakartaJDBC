package org.heriberto.app.service.interfaces;

import org.heriberto.app.models.Courses;

import java.util.List;
import java.util.Optional;

public interface ICourseService {

    List<Courses> findAll();
    List<Courses> getName(String name);
    Optional<Courses> byId(Long id);
    void save(Courses courses);
    void delete(Long id);
}
