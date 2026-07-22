package four.jdbc.data.retrival;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class four_jdbc_retrival {

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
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
		String sql= "select * FROM studentinfo";
		ResultSet rs = statement.executeQuery(sql);
		
		//process the result
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+ " "+ rs.getString(2) +" "+ rs.getInt(3)+" "+ rs.getString(4));
		}
		
		//close the resources
		rs.close();
		statement.close();
		connect.close();
	}

	}

