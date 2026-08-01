import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/Twelve_MVC")
public class Twelve_MVC extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uname = request.getParameter("uname");
		String emailID = request.getParameter("email");
		String upassword = request.getParameter("password");
		String ucity = request.getParameter("ucity");
		
		Model model=new Model();
		model.setUname(uname);
		model.setEmail(emailID);
		model.setUpassword(upassword);
		model.setUcity(ucity);
		
		
		int row = model.register();
		HttpSession session = request.getSession();
		session.setAttribute("name", uname);
		if (row == 0)
		{
			response.sendRedirect("/Twelve_MVC/failure.jsp");
		}
		else
		{
			response.sendRedirect("/Twelve_MVC/success.jsp");
		}
	}

}

//Previouysly we were taking form data into our servlet and in the same servlet we are writing the logic that is responsible and then we are connecting to database inside the servlet this is not good
//In reality we have so many files and writing everything in one file is not feasible so we follow architecture pattern MVC(Model View Controller)
//Whatever data which we use to connect to our database whether to fetch the data, store the data etc.. we keep in Model
//Whatever visible to the client we will write in View
//Controller whose duty is to handle the request coming from client and if there is any request to access the data controller will take the data receiving from the client and it will redirect to model
