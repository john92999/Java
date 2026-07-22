package five.JDBC.Delete.Record;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class five_JDBC_DELETE_RECORD {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//Load and Register the Driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Establish the connection
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password= "John@13081997";
		Connection connect = DriverManager.getConnection(url, user, password);
		
		//Creating Statement
		Statement statement= connect.createStatement();
		
		//execute query
		String sql = "Delete FROM studentinfo where id=1";
		int rowsAffected = statement.executeUpdate(sql);
		if (rowsAffected == 0) {
			System.out.println("Failed to delete the record");
		}
		else {
			System.out.println("Record deleted successfully");
		}
		
		//close the resources
		statement.close();
		connect.close();

	}

}
