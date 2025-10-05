package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.bean.StudentBean;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FourthServlet extends HttpServlet 
{
	private static final long serialVersionUID = 1L;

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		StudentBean s = (StudentBean)request.getAttribute("student");
		
		PrintWriter out = response.getWriter();
		out.print("<h1>FourthServlet : service()----</h1>");
//		out.print("<h3>"+s.getRno()+" "+s.getName() +" "+s.getStd()+"</h3>");
	}
}