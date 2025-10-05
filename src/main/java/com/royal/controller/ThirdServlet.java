package com.royal.controller;

import java.io.IOException;

import com.royal.bean.StudentBean;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ThirdServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		 // Get existing session without creating a new one
        HttpSession session = request.getSession(false);

        if (session == null) 
        {
            response.sendRedirect("login.html");
        }
		
//		StudentBean sbean = new StudentBean(1, "Nakshi", 9);
//		request.setAttribute("student", sbean);
		
		// Data---sbean
		
		RequestDispatcher rd = request.getRequestDispatcher("fourthServlet");
		rd.forward(request, response);
		
	}
}
