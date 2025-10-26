package com.royal.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class AuthenticateFilter implements Filter 
{
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException 
	{
		// Pre-Filtering
		// code
		System.out.println("Pre-Filtering");
		
		chain.doFilter(request, response);
		
		// Post-Filtering
		// code
		System.out.println("Post-Filtering");
	}
}
