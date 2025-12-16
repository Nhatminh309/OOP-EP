package isd.aims.main.entity.db.dao.report;

import isd.aims.main.entity.report.ProfitReportRow;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static isd.aims.main.entity.db.SQLiteConnection.getConnection;

public class ReportDAO {
    public static List<ProfitReportRow> getProfitRows(LocalDate start, LocalDate end) {
        String sql = "SELECT m.id, m.title, m.price, m.value, SUM(om.quantity) as sold_qty " +
                "FROM `Order` o " +
                "JOIN OrderMedia om ON o.id = om.orderID " +
                "JOIN Media m ON m.id = om.mediaID " +
                "JOIN PaymentTransaction t ON t.orderID = o.id " +
                "WHERE date(t.createAt) BETWEEN ? AND ? " +
                "GROUP BY m.id, m.title, m.price, m.value";
        List<ProfitReportRow> rows = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, start.toString());
            stmt.setString(2, end.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    rows.add(new ProfitReportRow(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getInt("price"),
                            rs.getInt("value"),
                            rs.getInt("sold_qty")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows;
    }
}
