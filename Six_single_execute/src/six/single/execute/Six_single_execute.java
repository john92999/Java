package six.single.execute;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Six_single_execute {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//Establish the connection
		String url="jdbc:mysql://localhost:3306/jdbclearning";
		String user="root";
		String password= "John@13081997";
		Connection connect = DriverManager.getConnection(url, user, password);
		
		//Creating Statement
		Statement statement= connect.createStatement();
		String sql = "SELECT * FROM studentinfo";
		//execute query
		boolean status = statement.execute(sql); //The return will be true or false based on the SQL query it will execute and change to True or False, Even select query will return true or false
		if (status) {
			ResultSet rs = statement.getResultSet();
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getInt(2)+ " " + rs.getInt(3)+ " " + rs.getInt(4));
			}
		}
		else {
			int rows_affected = statement.getUpdateCount();
			if (rows_affected==0) {
				System.out.println("Operation Failed");
			}
			else {
				System.out.println("Operation Successful");
			}
		}
		//close the resources
		statement.close();
		connect.close();

	}

}
