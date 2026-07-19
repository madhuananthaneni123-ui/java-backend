

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class register extends HttpServlet {
	

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("fullname");
		String email=request.getParameter("email");
		int phone=Integer.parseInt(request.getParameter("phone"));
		String gender=request.getParameter("gender");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/jdbc";
			String user="root";
			String password="root";
			Connection connect=DriverManager.getConnection(url,user, password);
			
			PreparedStatement pst=connect.prepareStatement("INSERT INTO register (sname,phone,email,gender)"+"VALUES(?,?,?,?)");
			pst.setString(1,name);
			pst.setInt(2,phone);	
			pst.setString(3,email);
			pst.setString(4,gender);
			
			int row=pst.executeUpdate();
			PrintWriter writer=response.getWriter();
			if(row==0) {
				writer.println("<h1> register successful</h1>");
			}
			else {
				writer.println("<h1>register not successful</h1>");
			}
			pst.close();
			writer.close();
			connect.close();
		}
		catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
