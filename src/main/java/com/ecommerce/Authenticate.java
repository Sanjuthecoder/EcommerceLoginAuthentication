package com.ecommerce;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import java.sql.*;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Authenticate")
public class Authenticate extends HttpServlet {
	

	private static final long serialVersionUID = 1L;
       
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection connection = null; 
		  PreparedStatement psAuthenticateUser =  null; 
		  ResultSet resultAuthenticate = null; 
		   System.out.println("in servlet");
		  try { 
		   Class.forName("com.mysql.cj.jdbc.Driver"); 
		    
		   connection = DriverManager.getConnection("jdbc:mysql://localhost/batch2","dacbatch2","dac@batch2"); 
		    
		   psAuthenticateUser = connection.prepareStatement("select * from users where UsernAme=? and password=?"); 
		    
		   PrintWriter out = response.getWriter(); 
		 
		   String userName = request.getParameter("userName"); 
		   String password = request.getParameter("password"); 
		 
		   //psAuthenticateUser.clearParameters(); 
		    
		   psAuthenticateUser.setString(1, userName); 
		   psAuthenticateUser.setString(2, password); 
		    
		   resultAuthenticate = psAuthenticateUser.executeQuery(); 
		   if(resultAuthenticate.next()) {
			  response.sendRedirect("Category?userName=" + 
					  userName);
		     out.println("Authentication Successful"); 
		   }
		   else {
			   response.sendRedirect("Login");
		    out.println("Authentication Failure"); 
		   
		   }
		  } catch (ClassNotFoundException e) { 
		   // TODO Auto-generated catch block 
		   e.printStackTrace(); 
		  } catch (SQLException e) { 
		   // TODO Auto-generated catch block 
		   e.printStackTrace(); 
		  } catch (IOException e) { 
		   // TODO Auto-generated catch block 
		   e.printStackTrace(); 
		  } 
		  finally 
		  { 
		   try { 
		    if(resultAuthenticate!=null) 
		     resultAuthenticate.close(); 
		    if(psAuthenticateUser!=null) 
		     psAuthenticateUser.close(); 
		    if(connection!=null) 
		     connection.close(); 
		   } catch (SQLException e) { 
		    // TODO Auto-generated catch block 
		    e.printStackTrace(); 
		   }

	
		  }
}
}

