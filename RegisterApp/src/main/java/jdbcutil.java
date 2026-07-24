

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcutil {

	static {
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}
	public static Connection getConnection() throws SQLException {
		String url="jdbc:mysql://localhost:3306/jdbc";
		String name="root";
		String pass="root";
		 return DriverManager.getConnection(url, name, pass);
	}
	public static void closeConnection(Connection connect,Statement statement) throws SQLException {
		if(connect!=null) {
		connect.close();}
		if(statement!=null) {
		statement.close();
		}
	}
}
