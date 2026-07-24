

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Register")
public class Register extends HttpServlet {
		public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			int phone=Integer.parseInt(request.getParameter("phone"));
			String country=request.getParameter("country");
			model mo=new model();
			mo.setCountry(name);
			mo.setPhone(phone);
			mo.setEmail(email);
			mo.setCountry(country);
			
			int row=mo.register();
			HttpSession session = request.getSession();
			session.setAttribute("name", name);
			if(row==0) {
				response.sendRedirect("/RegisterApp/failure.jsp");
			}
			else {
				response.sendRedirect("/RegisterApp/success.jsp");
			}
		}

}
