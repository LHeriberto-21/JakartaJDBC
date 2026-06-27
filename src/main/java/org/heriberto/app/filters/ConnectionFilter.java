package org.heriberto.app.filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import org.heriberto.app.utils.ConnectionJDBC;
import org.heriberto.app.exceptions.ServiceJdbcException;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebFilter("/*")
public class ConnectionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        try (Connection connection = ConnectionJDBC.getConnection()) {

            if (connection.getAutoCommit()) {
                connection.setAutoCommit(false);
            }
            try {

                servletRequest.setAttribute("connection", connection);
                filterChain.doFilter(servletRequest, servletResponse);
                connection.commit();

            } catch (SQLException | ServiceJdbcException es) {

                connection.rollback();
                ((HttpServletResponse)servletResponse)
                        .sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Ha ocurrido un error en el servidor");
            }
        } catch (SQLException | ServiceJdbcException exceptions) {
            throw new RuntimeException(exceptions.getMessage(), exceptions.getCause());
        }
    }
}