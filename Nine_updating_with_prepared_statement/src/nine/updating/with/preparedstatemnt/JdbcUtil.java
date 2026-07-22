package nine.updating.with.preparedstatemnt;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;

public class JdbcUtil {
	static {
		//Load and register the driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} 
		catch(ClassNotFoundException e) 
		{
			e.printStackTrace();
		}
	}
	public static Connection getConnection() throws SQLException{
		//Establish the connection
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password= "John@13081997";
		return DriverManager.getConnection(url, user, password);
	}
	public static void closeConnection(Connection connect, PreparedStatement pstatement) throws SQLException {
		pstatement.close();
		connect.close();
	}
}
