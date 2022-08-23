package com.github.mathews.validator;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author github.com/Mboscolo1
 */
public class ConnectionValidator {

    public boolean validate(DataSource dataSource) throws SQLException {
        final Connection connection = dataSource.getConnection();
        return connection != null && !connection.isClosed();
    }
}