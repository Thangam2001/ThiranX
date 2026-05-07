package db;

import util.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL= Config.get("DB_URL");
    private static final String USER= Config.get("DB_USER");
    private static final String PASSWORD= Config.get("DB_PASSWORD");

    public static Connection getCon() throws SQLException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL,USER,PASSWORD);
        }catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found!",e);
        }
    }
}
