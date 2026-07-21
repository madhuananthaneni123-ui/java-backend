

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

/**
 * Servlet implementation class firstserveltapp
 */
@WebServlet("/firstservelt")
public class firstserveltapp extends HttpServlet {
	public firstserveltapp() {
		System.out.println("Servelt object is created by internally by created");
	}
			public void doPost(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response) throws ServletException, IOException 
		{
			request.getParameter("name");
			request.getParameter("country");
			response.getWriter();
			
		}

}
