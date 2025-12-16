package isd.aims.main.entity.db.dao.Media;

import isd.aims.main.entity.db.DAO;
import isd.aims.main.entity.db.dao.order_media.OrderMediaDAO;
import isd.aims.main.entity.media.Media;
import isd.aims.main.entity.order.OrderMedia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static isd.aims.main.entity.db.SQLiteConnection.getConnection;

public class MediaDAO extends DAO<Media> {
    private static final MediaDAO mediaDAO = new MediaDAO();
    public static MediaDAO getInstance(){
        return mediaDAO;
    }
    @Override
    public List<Media> getAll() {
        String query = "SELECT * FROM media";
        try {
            return findAll(query, new MediaMapDbToClass());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    @Override
    public Media getById(int id) {
        String query = "SELECT * FROM media WHERE id = ?";
        try {
            return findOne(query, new MediaMapDbToClass(), id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Media add(Media media) {
        String query = "INSERT INTO media (type, category, price, quantity, title, value, imageUrl) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, media.getType());
            stmt.setString(2, media.getCategory());
            stmt.setInt(3, media.getPrice());
            stmt.setInt(4, media.getQuantity());
            stmt.setString(5, media.getTitle());
            stmt.setInt(6, media.getValue());
            stmt.setString(7, media.getImageURL());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Insert media failed, no rows affected.");
            }

            // Lấy id vừa insert theo kiểu SQLite
            try (Statement stmt2 = conn.createStatement();
                 ResultSet rs = stmt2.executeQuery("SELECT last_insert_rowid()")) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    media.setId(id);
                    return media;
                } else {
                    throw new SQLException("Insert media failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }



    @Override
    public boolean update(Media media) {
        String query = "UPDATE media\n" +
                "SET type = ?,\n" +
                "    category = ?,\n" +
                "    price = ?,\n" +
                "    quantity = ?,\n" +
                "    title = ?,\n" +
                "    value = ?,\n" +
                "    imageUrl = ?\n" +
                "WHERE id = ?;";
        try {
            return executeUpdate(query, media.getType(), media.getCategory(), media.getPrice(), media.getCurrentQuantity(), media.getTitle(), media.getValue(), media.getImageURL(), media.getId()) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        String query = "DELETE FROM media WHERE id = ?";
        try {
            return executeUpdate(query, id) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    // Thêm lệnh cho phần refund
    // Cập nhật lại số lượng sản phẩm
    public boolean updateBeforeRefund(int mediaId, int orderQuantity) {
        String query = "UPDATE Media SET quantity = (quantity + ?) WHERE id = ?";
        try {
            return executeUpdate(query, orderQuantity, mediaId) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
