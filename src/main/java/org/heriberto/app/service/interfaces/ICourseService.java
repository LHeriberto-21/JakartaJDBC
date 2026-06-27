package org.heriberto.app.service.interfaces;

import org.heriberto.app.models.Courses;

import java.util.List;

public interface ICourseService {

    List<Courses> findAll();
    List<Courses> getName(String name);
    Courses byId(Long id);
    void save(Courses courses);
    void delete(Long id);
}
