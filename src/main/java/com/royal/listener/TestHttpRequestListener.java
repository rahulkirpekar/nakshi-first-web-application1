package com.royal.listener;

import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class TestHttpRequestListener implements ServletRequestListener 
{
	@Override
	public void requestInitialized(ServletRequestEvent request) 
	{
		System.out.println("TestHttpRequestListener(Request Object created) : requestInitialized()");
	}
	@Override
	public void requestDestroyed(ServletRequestEvent response) 
	{
		System.out.println("TestHttpRequestListener(Request Object Destroyed)  : requestDestroyed()");
		
	}
}
