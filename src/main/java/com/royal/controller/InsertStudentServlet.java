package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.bean.StudentBean;
import com.royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class InsertStudentServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session = request.getSession(false);

        if (session == null) 
        {
            response.sendRedirect("login.html");
        }
		response.setContentType("text/html");
		
		String fullName    = request.getParameter("fullname");
		String email       = request.getParameter("email");
		String dob         = request.getParameter("dob");
		String gender      = request.getParameter("gender");
		String course[]      = request.getParameterValues("course");
		String phone       = request.getParameter("phone");
		
		
		PrintWriter out=	response.getWriter();	
		boolean flag = false;
		StudentBean sbean = new StudentBean();
		if(!StringUtils.isValidString(fullName)) 
		{
			flag = true;
			request.setAttribute("fullNameErr", "<font color ='red'>Please enter Valid FullName</font>");
		}
		else 
		{
			sbean.setFullName(fullName);
		}
		
		if(!StringUtils.isValidString(email)) 
		{
			flag = true;
			request.setAttribute("emailErr", "<font color ='red'>Please enter Valid Email</font>");
		}
		else 
		{
			sbean.setEmail(email);
		}
		
		if(!StringUtils.isValidString(dob)) 
		{
			flag = true;
			request.setAttribute("dobErr", "<font color ='red'>Please enter Valid Date of Birth</font>");
		}
		else 
		{
			sbean.setDob(dob);
		}
		
		if(!StringUtils.isValidString(gender)) 
		{
			flag = true;
			request.setAttribute("genderErr", "<font color ='red'>Please enter Valid Gender</font>");
		}
		else 
		{
			sbean.setGender(gender);
		}
		
		if(!StringUtils.isValidString(course)) 
		{
			flag = true;
			request.setAttribute("courseErr", "<font color ='red'>Please checked valid Course </font>");
		}
		else 
		{
			sbean.setCourse(course);
		}
		
		if(!StringUtils.isValidString(phone)) 
		{
			flag = true;
			request.setAttribute("phoneErr", "<font color ='red'>Please checked valid Phone </font>");
		}
		else 
		{
			sbean.setCourse(course);
		}
		
		RequestDispatcher rd = null;
		if(flag) 
		{
			request.setAttribute("studentBean", sbean);
			rd = request.getRequestDispatcher("studentregi.jsp");
			rd.forward(request, response);
		}else 
		{
			System.out.println("Everything is Proper");
			out.print("Fullname : " + fullName+"<br>");
			out.print("Email : " + email+"<br>");
			out.print("dob : " + dob+"<br>");
			out.print("Gender : " + gender+"<br>");
			out.print("Course : " );
			
			for (String name : course) 
			{
				out.print(name+"<br>");
			}
			out.print("phone : " + phone+"<br>");
		}
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		doGet(request, response);	
	}
}
