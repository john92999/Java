import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
//import java.io.PrintWriter;


@WebServlet("/Seven_redirecting_responses_to_html")
public class Seven_redirecting_responses_to_html extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public Seven_redirecting_responses_to_html() {
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  String name=request.getParameter("uname");
		  String ucity=request.getParameter("ucity");
		  System.out.println("Name "+ name + " City "+ ucity);
//		  PrintWriter writer = response.getWriter();
		  
		  response.sendRedirect("/success.jsp");
		  
//		  writer.println("Hello "+ name);
//		  writer.println(" I know you're from "+ucity);
//		  writer.println("<html> <head> <title> Second App</title></head>");
//		  writer.println("<body bgcolor='cyan'> <h1><marquee> Welcome to our dynamic app </marquee></h1>");
//		  writer.println("<table>");
//		  writer.println("<tr> <th>NAME</th>  <th>CITY</th> </tr>");
//		  writer.println("<tr><td> "+name+"</td> <td> "+ucity+"</td> </tr>");
//		  writer.println("</table></body>");	
//		  writer.println("</html>");
//		  writer.close();
		  
// the above is not good as java code should only build the logic and printing and output should be taken by the html
// Through HTML sending the files data which will be transforming is not possible we use JSP to transfer that data	
// We will be using response.sendRedirect to send the data
	}

}
