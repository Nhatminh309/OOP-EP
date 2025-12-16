package isd.aims.main.entity.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Logger;
import isd.aims.main.utils.Utils;

public class SQLiteConnection  {

    private static Logger LOGGER = Utils.getLogger(Connection.class.getName());

    public static Connection getConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            String connectionString = "jdbc:sqlite:src/main/resources/isd/aims/main/assets/db/aims.db";
            Connection conn = DriverManager.getConnection(connectionString);
            LOGGER.info("Connect database successfully");
            return conn;
        } catch (Exception e) {
            LOGGER.info(e.getMessage());
            return null;
        }
    }
}
