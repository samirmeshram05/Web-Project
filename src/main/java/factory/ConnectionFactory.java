package factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

	private static Connection con = null; // static ref var

	static {
		try {

			Class.forName("com.mysql.cj.jdbc.Driver"); // driver load

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/advdb", "root", "Samir@123"); // connection
																											// stablished

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getcon() // static method
	{
		return con;
	}
}