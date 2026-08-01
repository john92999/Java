

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Five_doGet_doPost")
public class Five_doGet_doPost extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Control in servlet/controller");
		String name = request.getParameter("uname");
		String city = request.getParameter("ucity");
		
		if (name.equals("Rohan") && city.equals("Pune")) {
			System.out.println("He is the correct Rohan logged in");
		}
		else {
			System.out.println("Different Rohan logged in");
		}
	}

	//Once the form is submitted the parameters which are sent in the form will be sent here

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
