package ten.batch.update;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Ten_batch_update {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Connection connect = null;
		PreparedStatement pstatement = null;
		try {
			connect = JdbcUtil.getConnection();
			//Creating Statement
			pstatement = connect.prepareStatement("UPDATE studentinfo SET sage=? where id=?");
			pstatement.setInt(1,20);
			pstatement.setInt(2,1);
			pstatement.addBatch();
			pstatement.setInt(1,21);
			pstatement.setInt(2,2);
			pstatement.addBatch();
			
			int[] rowsAffected = pstatement.executeBatch();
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
	
