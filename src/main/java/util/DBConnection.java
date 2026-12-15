package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String URL =
        "jdbc:mysql://localhost/foodkeeper";

	private static final String USER =
		    System.getenv("FOODKEEPER_DB_USER");

	private static final String PASS =
		    System.getenv("FOODKEEPER_DB_PASSWORD");

    public static Connection getConnection()
            throws SQLException {
    	
    	System.out.println("ユーザー名設定済み：" +
    	        (USER != null && !USER.isBlank()));

    	    System.out.println("パスワード設定済み：" +
    	        (PASS != null && !PASS.isEmpty()));

        return DriverManager.getConnection(URL, USER, PASS);
    		}
}
