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


@WebServlet("/Products")
public class Products extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psProducts = null;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		super.init(config);

		try {
			ServletContext application = getServletContext();
			Class.forName(application.getInitParameter("driverClass"));
			
			connection = DriverManager.getConnection(application.getInitParameter("dbUrl"), application.getInitParameter("dbUserName"), application.getInitParameter("dbPassword"));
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
			
			if (psProducts != null)
				psProducts.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//have to set the connection
		
		ResultSet rsProducts = null;
		try {
			
			
			psProducts = connection.prepareStatement("select * from products where customerId=?");
			
			String tmpId = request.getParameter("catId"); 
			int categoryId = Integer.parseInt(tmpId);
			
			psProducts.setInt(1, categoryId);
			
			
			PrintWriter out = response.getWriter();
			rsProducts = psProducts.executeQuery();
			
			System.out.println(rsProducts);
			out.println("<html>"); 
			out.println("<body>"); 
//			out.println("Welcome <b>" + userName + "</b><br/>"); 
			out.println("<table border='1'>"); 
			out.println("<tr>"); 
			out.println("<td>Name</td>"); 
//			out.println("<td>Description</td>"); 
//			out.println("<td>Price</td>"); 
			out.println("<td>Image</td>"); 
			out.println("</tr>"); 
			
			while(rsProducts.next()) 
			{ 
			out.println("<tr>"); 
			// URL Rewriting - Interservlet Communication 
			out.println("<td>" + rsProducts.getString("productName")+ "</td>");
//			out.println("<td>" + rsProducts.getString("productDescription") + "</td>");
//			out.println("<td>" + rsProducts.getFloat("productPrice")+ "</td>");
			out.println("<td><image src='"+ rsProducts.getString("productimageUrl") + "' height='60px' width='60px'/></td>"); 
			out.println("</tr>"); 
			} 
			out.println("</table>"); 
			out.println("</body>"); 
			out.println("</html>"); 
		} catch ( SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	
	

}
