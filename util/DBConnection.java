package util;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;


public class DBConnection {
	private static final String URL ="jdbc:mysql://localhost:3306/employee_db";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Yuvaraj@019";

	public static Connection getConnection() {
		
		Connection connection = null;
		
		try {
			connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		}
		catch (SQLException e) {
			System.out.println("Database is Connected Successfully!");
			e.printStackTrace();
		}
		return connection;
	}
}
