package seven.handling.exception;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class seven_handling_exception {

	public static void main(String[] args){
		Connection connect = null;
		Statement statement = null;
		try {
			connect = JdbcUtil.getConnection();
			//Creating Statement
			statement= connect.createStatement();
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
	}
		catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				JdbcUtil.closeConnection(connect, statement);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}

	}

}
