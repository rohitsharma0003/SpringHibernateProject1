package controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {

	static Connection con;

	public static Connection getConn() {
		try {
			if (con == null) {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "padmaja","padmaja");
			}
		}
		catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}
}
