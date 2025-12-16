package isd.aims.main.entity.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static isd.aims.main.entity.db.SQLiteConnection.getConnection;

public abstract class DAO<T> {


    protected DAO() {
        // Kết nối đã được thực hiện thông qua SQLiteConnection.getConnection()
    }

    protected PreparedStatement prepareStatement(Connection conn, String query, Object... params) throws SQLException {
        PreparedStatement preparedStatement = conn.prepareStatement(query);
        for (int i = 0; i < params.length; i++) {
            preparedStatement.setObject(i + 1, params[i]);
        }
        return preparedStatement;
    }

    protected T findOne(String query, MapDbToClass<T> mapper, Object... params) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement preparedStatement = prepareStatement(conn, query, params);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            return resultSet.next() ? mapper.mapRow(resultSet) : null;
        }
    }

    protected List<T> findAll(String query, MapDbToClass<T> mapper, Object... params) throws SQLException {
        List<T> results = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement preparedStatement = prepareStatement(conn, query, params);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                results.add(mapper.mapRow(resultSet));
            }
        }
        return results;
    }

    protected int executeUpdate(String query, Object... params) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement preparedStatement = prepareStatement(conn, query, params)) {
            return preparedStatement.executeUpdate();
        }
    }

    // Các phương thức trừu tượng cho các lớp con
    public abstract List<T> getAll();

    public abstract T getById(int id);

    public abstract T add(T t);

    public abstract boolean update(T t);

    public abstract boolean delete(int id);
}
