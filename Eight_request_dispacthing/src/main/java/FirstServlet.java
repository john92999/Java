

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Control in the first servlet");
		RequestDispatcher reqDispatch = request.getRequestDispatcher("/SecondServlet");
//		reqDispatch.forward(request, response);
		reqDispatch.include(request, response);
		PrintWriter writer = response.getWriter();
		writer.println("<h1>Response from Servlet one</h1>");
		writer.close();
	}

}

//If we have 2 servlet java files such that the request of one should be sent to second java and then we have to receive response from second servlet/java file that process is called Request Dispatching 
//Forward - It will forward the request of First Java to Second Java file
//Include - It will send the response from the first servlet but it will include the response coming from second servlet too in the first servlet