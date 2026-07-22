package nine.updating.with.preparedstatemnt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class nine_updating_with_preparedstatement {

	public static void main(String[] args) {
		Connection connect = null;
		PreparedStatement pstatement = null;
		PreparedStatement pstatement2 = null;
		try {
			connect = JdbcUtil.getConnection();
			//Creating Statement
			pstatement = connect.prepareStatement("UPDATE studentinfo SET sage=? WHERE id=?"); 
			Scanner scan = new Scanner(System.in);
			System.out.println("Enter the sage which you wnat to update : ");
			Integer age = scan.nextInt();
			
			System.out.println("Enter from which id you want to update: ");
			Integer id = scan.nextInt();
			
			pstatement.setInt(1, age);
			pstatement.setInt(2, id);
			
			int rowsAffected = pstatement.executeUpdate();
			if (rowsAffected == 0) {
				System.out.println("Unable to insert the data");
			}
			else {
				System.out.println("Data inserted successfully");
			}
			
			pstatement2 = connect.prepareStatement("SELECT id, sname, sage, scity FROM studentinfo where id=?");
			System.out.println("Enter from which id to get the data from: ");
			Integer id2 = scan.nextInt();
			pstatement2.setInt(1, id2);
			
			ResultSet rs = pstatement2.executeQuery();
			if (rs.next()) {
				Integer sid = rs.getInt(1);
				String name = rs.getString(2);
				Integer sage = rs.getInt(3);
				String scity = rs.getString(4);
				System.out.println(sid + " " + name + " " + sage + " " + scity);
			}
			else {
				System.out.println("There is no record with id" + id2);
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

