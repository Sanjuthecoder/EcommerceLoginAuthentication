package com.ecommerce;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Category")
public class Category extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null; 
	PreparedStatement psCategory =  null; 
   
	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		super.init(config);

		try {
			ServletContext application = getServletContext();
			Class.forName(application.getInitParameter("driverClass"));
			
			connection = DriverManager.getConnection(application.getInitParameter("dbUrl"), application.getInitParameter("dbUserName"), application.getInitParameter("dbPassword"));
			 psCategory = connection.prepareStatement("select * from category");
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
			
			if (psCategory != null)
				psCategory.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//set the connection
		
		ResultSet resultCategory = null; 
		try { 
			//load the driver
		
		
		 
		PrintWriter out = response.getWriter(); 
		String userName = request.getParameter("userName"); 
		out.println("<html>"); 
		out.println("<body>"); 
//		out.println("Welcome <b>" + userName + "</b><br/>"); 
		out.println("<table border='1'>"); 
		out.println("<tr>"); 
		out.println("<td>Name</td>"); 
		out.println("<td>Description</td>"); 
		out.println("<td>Image</td>"); 
		out.println("</tr>"); 
		resultCategory = psCategory.executeQuery(); 
		while(resultCategory.next()) 
		{ 
		out.println("<tr>"); 
		// URL Rewriting - Interservlet Communication 
		out.println("<td><a href='Products?userName=" + userName + "&catId=" + resultCategory.getInt("categoryId") +"'>" + resultCategory.getString("categoryName") + "</a></td>");
		out.println("<td>" + resultCategory.getString("categoryDescription") + "</td>");	
		out.println("<td><image src='"+ resultCategory.getString("categoryImageUrl") + "' height='60px' width='60px'/></td>"); 
		out.println("</tr>"); 
		} 
		out.println("</table>"); 
		out.println("</body>"); 
		out.println("</html>"); 
		} catch (SQLException e) { 
		// TODO Auto-generated catch block 
		e.printStackTrace(); 
		} catch (IOException e) { 
		// TODO Auto-generated catch block 
		e.printStackTrace(); 
		} 
		
	}


}
