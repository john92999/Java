//Any Normal Java class can be called as a servlet class if either the class is implementing servlet interface or extending one of the implementing classes of servlet called the HTTPS servlet

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/Five_servlet_lifecycle")
public class Five_servlet_lifecycle extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	static {
		System.out.println("Servlet is loaded....");
	}
	
	public Five_servlet_lifecycle() {
		System.out.println("Servlet object is created");
	}

	public void init(ServletConfig config) throws ServletException {
		System.out.println("Servlet initialized...");
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("Service method to handle http requests and to respond back");
	}

	public void destroy() {
		System.out.println();
	}


}


//The moment we start the server the class the servlet application will be loaded
//During Class loading Static block will be executed later the server container i.e the web container it will create the object for it and during loading what ever is present in staic block will be executed
//Internally the container will create the object and then during the object inintiantion constructor will be executed
//Later it will give a call to init method and upon request coming from client for every method service will be executed based on no of requests coming from the client
//When everything is done when we stop the container or stop the server internally destroy method will be called and whatever servlet is there it will be destroyed