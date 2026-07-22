package eight.prepared.statement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Eight_prepared_statement {

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstatement = null;
		try {
			connect = JdbcUtil.getConnection();
			//Creating Statement
			pstatement = connect.prepareStatement("INSERT INTO studentinfo(id, sname, sage, scity) VALUES(?, ?, ?, ?)"); //we are not kepping values here we are just keeping placeholder at runtime we will inject the value
			Scanner scan = new Scanner(System.in);
			System.out.println("Enter your id: ");
			Integer id = scan.nextInt();
			
			System.out.println("Enter your name: ");
			String name = scan.next();
			
			System.out.println("Enter your age: ");
			Integer age = scan.nextInt();
			
			System.out.println("Enter your city: ");
			String city = scan.next();
			
			pstatement.setInt(1, id);
			pstatement.setString(2, name);
			pstatement.setInt(3, age);
			pstatement.setString(4, city);
			
			int rowsAffected = pstatement.executeUpdate();
			if (rowsAffected == 0) {
				System.out.println("Unable to insert the data");
			}
			else {
				System.out.println("Data inserted successfully");
			}
	}
		catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				JdbcUtil.closeConnection(connect, pstatement);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}


	}

}
