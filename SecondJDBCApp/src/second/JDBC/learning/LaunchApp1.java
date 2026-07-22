package second.JDBC.learning;
import java.sql.*;

public class LaunchApp1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException
	{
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
		String sql = "INSERT INTO studentinfo(id, sname, sage, scity) VALUES(1, 'Rohan', 17, 'Bengaluru')"; 
		int rowsaffected = statement.executeUpdate(sql);
		if (rowsaffected==0) 
		{
			System.out.println("Unable to insert the data");
		}
		else
		{
			System.out.println("Data inserted successfully");
		}
		
		//process the result
		
		//close the resources
		statement.close();
		connect.close();
	}

}

/*
 
 I have download https://dev.mysql.com/downloads/file/?id=552110 jar file from here and added it as a external library in the project
 
 */