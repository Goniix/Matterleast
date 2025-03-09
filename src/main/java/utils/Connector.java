package utils;

import org.intellij.lang.annotations.Language;

import java.sql.*;

public class Connector implements AutoCloseable {
    private final Connection connection;
    private PreparedStatement statement;

    public Connector(@Language("SQL") String sql) {
        this.connection = DS.getConnection();
        try {
            if (this.connection == null) throw new DS.InvalidConnectionException("Invalid connection");
            this.statement = connection.prepareStatement(sql);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet executeQuery() throws SQLException {
        System.out.println("Query: " + statement.toString());
        return statement.executeQuery();
    }

    public int executeUpdate() throws SQLException {
        System.out.println("Update: " + statement.toString());
        return statement.executeUpdate();
    }

    public void setString(int parameterIndex, String x) throws SQLException {
        statement.setString(parameterIndex, x);
    }

    public void setInt(int parameterIndex, int x) throws SQLException {
        statement.setInt(parameterIndex, x);
    }

    public void setBytes(int parameterIndex, byte[] x) throws SQLException {
        statement.setBytes(parameterIndex, x);
    }

    public void setBoolean(int parameterIndex, boolean x) throws SQLException {
        statement.setBoolean(parameterIndex, x);
    }

    public void setNull(int parameterIndex) throws SQLException {
        statement.setNull(parameterIndex, java.sql.Types.NULL);
    }

    @Override
    public void close() throws DS.InvalidConnectionException {
        if (connection == null) throw new DS.InvalidConnectionException("Invalid connection");
        try {
            connection.close();
            if(DS.conLog) System.out.println("[Connection closed]");
        } catch (SQLException e) {
            System.out.println("[Could not close connection: " + e.getMessage()+"]");
        }
    }
}
