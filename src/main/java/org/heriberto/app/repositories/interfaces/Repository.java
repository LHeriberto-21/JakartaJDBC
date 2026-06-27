package org.heriberto.app.repositories.interfaces;

import java.sql.SQLException;
import java.util.List;

public interface Repository<T> {

    List<T> getAll() throws SQLException;

    T byId(Long id)  throws SQLException;

    List<T> byName(String name) throws SQLException;

    void save(T t)  throws SQLException;

    void deleteById(Long id)  throws SQLException;
}
