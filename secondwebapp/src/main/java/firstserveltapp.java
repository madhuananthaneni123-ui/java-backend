

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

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
			String name=request.getParameter("name");
			String co=request.getParameter("country");
			PrintWriter writer=response.getWriter();
			writer.println("Hello"+" "+name+" country is"+co);
			writer.close();
		}

}
