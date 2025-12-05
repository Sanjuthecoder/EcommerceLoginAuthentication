package com.ecommerce;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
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
import java.sql.ResultSet;
import java.sql.SQLException;


@WebServlet("/Register")
public class Register extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null; 
	  PreparedStatement psRegisterUser =  null;  
   
	  @Override
		public void init(ServletConfig config) throws ServletException {
			// TODO Auto-generated method stub
			super.init(config);

			try {
				ServletContext application = getServletContext();
				Class.forName(application.getInitParameter("driverClass"));
				
				connection = DriverManager.getConnection(application.getInitParameter("dbUrl"), application.getInitParameter("dbUserName"), application.getInitParameter("dbPassword"));
				psRegisterUser = connection.prepareStatement("select * from users where UsernAme=? and password=?");
			} catch (ClassNotFoundException|SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				throw new ServletException("Failed to intialize Authentication",e);
			} 

		}
		
		@Override
		public void destroy() {
			super.destroy();
			try {
				
				if (psRegisterUser != null)
					psRegisterUser.close();
				if (connection != null)
					connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		  PreparedStatement psSelect = null;
		  int resultRegister =0 ; 
		   System.out.println("in servlet");
		 
		   try {			    
			   psRegisterUser = connection.prepareStatement("insert into users (userName,password,email,mobileNo) values (?,?,?,?)"); 
			   psRegisterUser.setString(1,new String(request.getParameter("userName")));
			   psRegisterUser.setString(2, new String(request.getParameter("password")));
			   psRegisterUser.setString(3, new String(request.getParameter("email")));
			   psRegisterUser.setString(4, new String(request.getParameter("mobileNo")));
			    
			   PrintWriter out = response.getWriter();
			  psSelect = connection.prepareStatement("select * from users where UsernAme=?");
			  psSelect.setString(1, new String(request.getParameter("userName")));
			  
			   
			   
			 if(psSelect.executeQuery().next()) {
				 
				 out.println("<html>"); 
					out.println("<body>"); 
					out.println("<p>UserName exits<p>");
				 out.println("<button><a href='newUser.html'>Back</a></button>");
					out.println("</body>"); 
					out.println("</html>"); 
			 }
			 else {
;			   resultRegister = psRegisterUser.executeUpdate();
			   if(resultRegister>0) {
			   out.println(request.getParameter("userName") + "has been added");
			   response.sendRedirect("Login.html");
			   }
			   else {
				   out.println("Unsuccessful");
			   }
			 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		 
	}

	

}
