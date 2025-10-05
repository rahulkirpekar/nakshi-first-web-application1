package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// SimpleClass--convert into Servlet

// HttpServlet--[Servlet-api.jar]
public class FirstServlet extends HttpServlet
{
	
	@Override
	public void init() throws ServletException 
	{
		System.out.println("FirstServlet---init()");
	}
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		PrintWriter out = response.getWriter();
		out.println("<h1>FirstServlet--service()--Hi I am FirstServlet</h1>");
		
		ServletConfig config = getServletConfig();	
		
		String cLang = config.getInitParameter("CLanguage");
		String cPlusLang = config.getInitParameter("C++Language");
		String javaLang = config.getInitParameter("JavaLanguage");
		String pythonLang = config.getInitParameter("PythonLanguage");
		out.println("cLang : " + cLang+"</br>");
		out.println("cPlusLang : " + cPlusLang+"</br>");
		out.println("javaLang : " + javaLang+"</br>");
		out.println("pythonLang : " + pythonLang+"</br>");
		
		out.print("------------------------------------------------<br>");

		ServletContext context = getServletContext();
		
		String subject1=context.getInitParameter("subject1");
		String subject2=context.getInitParameter("subject2");
		String subject3=context.getInitParameter("subject3");
		
		out.println("subject1 : " + subject1+"</br>");
		out.println("subject2 : " + subject2+"</br>");
		out.println("subject3 : " + subject3+"</br>");
		
		
		
	}
	@Override
	public void destroy() 
	{
		System.out.println("FirstServlet---destroy()");
	}
}
