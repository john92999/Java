

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@WebServlet("/FirstRegister")
public class FirstRegister extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Control in Servlet");
		
		String uname = request.getParameter("uname");
		String emailId = request.getParameter("email");
		String upassword = request.getParameter("password");
		String ucity = request.getParameter("ucity");
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql//localhost:3306/personalinfo";
			String user = "root";
			String password = "John@13081997";
			Connection connect = DriverManager.getConnection(url, user, password);
			PreparedStatement pstmnt= connect.prepareStatement("INSERT INTO personalinfo(uname, email, upassword, ucity) + values(?, ?, ?, ?)");
			pstmnt.setString(1, uname);
			pstmnt.setString(2, emailId);
			pstmnt.setString(1, upassword);
			pstmnt.setString(1, ucity);
			
			int rows_affected = pstmnt.executeUpdate();
			
			PrintWriter pw = response.getWriter();
			
			if (rows_affected !=0) 
			{
				pw.println("<h1>Registration Success</h1>");
			}
			else
			{
				pw.println("<h1>Registration Failed</h1>");
			}
			pstmnt.close();
			connect.close();
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}

}
