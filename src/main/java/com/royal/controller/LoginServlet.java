package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.dao.UserDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		// set MIME
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		out.print("LoginServlet--service()</br>");
		
		String userName = request.getParameter("userName");
		String password = request.getParameter("password");

		boolean flag = false;
		RequestDispatcher rd = null;
		

		if ((userName.trim().length()>0) && (password.length() > 0) ) 
		{
			if(UserDao.authenticate(userName, password)) 
			{
				HttpSession session = request.getSession();
				
				session.setAttribute("userName", userName);
	            
				flag = true;
			}
		}else 
		{
                request.setAttribute("errorMessage", "Invalid username or password!");
                rd = request.getRequestDispatcher("login.jsp");
		}
		if(flag) 
		{
			rd = request.getRequestDispatcher("studentregi.jsp");
		}else 
		{
			rd = request.getRequestDispatcher("login.html");
		}
		rd.forward(request,response);
	}
}
