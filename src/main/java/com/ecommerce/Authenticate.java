package com.ecommerce;

import java.io.IOException;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebInitParam;
//import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import java.sql.*;
import java.io.PrintWriter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet(
//		initParams = {
//			@WebInitParam(name = "driverClass",value="com.mysql.cj.jdbc.Driver"),
//			@WebInitParam(name = "dbUrl",value="jdbc:mysql://localhost/batch2"),
//			@WebInitParam(name = "dbUserName",value="dacbatch2"),
//			@WebInitParam(name = "dbPassword",value="dac@batch2"),
//			},
//		urlPatterns = {"/Authenticate"})
public class Authenticate extends HttpServlet {

	private static final long serialVersionUID = 1L;
	Connection connection = null;
	PreparedStatement psAuthenticateUser = null;
	@Override
	public void init(ServletConfig config) throws ServletException {
		// TODO Auto-generated method stub
		super.init(config);

		try {
			ServletContext application = getServletContext();
			Class.forName(application.getInitParameter("driverClass"));
			
			connection = DriverManager.getConnection(application.getInitParameter("dbUrl"), application.getInitParameter("dbUserName"), application.getInitParameter("dbPassword"));
			psAuthenticateUser = connection.prepareStatement("select * from users where UsernAme=? and password=?");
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
			
			if (psAuthenticateUser != null)
				psAuthenticateUser.close();
			if (connection != null)
				connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ResultSet resultAuthenticate = null;

		try {

			PrintWriter out = response.getWriter();

			String userName = request.getParameter("userName");
			String password = request.getParameter("password");

			//to flush the previous values from it, bcz service always get called
			 psAuthenticateUser.clearParameters();

			psAuthenticateUser.setString(1, userName);
			psAuthenticateUser.setString(2, password);

			resultAuthenticate = psAuthenticateUser.executeQuery();
			if (resultAuthenticate.next()) {
				response.sendRedirect("Category?userName=" + userName);
				out.println("Authentication Successful");
			} else {
				response.sendRedirect("Login");
				out.println("Authentication Failure");

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
