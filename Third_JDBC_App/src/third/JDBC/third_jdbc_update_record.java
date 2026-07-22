package third.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class third_jdbc_update_record {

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
		String sql = "UPDATE studentinfo set sage=24 where id=1";
		int rowAffected = statement.executeUpdate(sql);
		if (rowAffected == 0)
		{
			System.out.println("Updation Failed");
		}
		else 
		{
			System.out.println("Updation Successful");
		}
		
		//process the result
		
		//close the resources
		statement.close();
		connect.close();
	}


	}

