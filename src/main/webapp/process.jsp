<?xml version="1.0" encoding="UTF-8" ?>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>Insert title here</title>
</head>
<body>

	<% 
	    String user = (String) session.getAttribute("userName");
	    if(user == null) 
	    {
	        response.sendRedirect("login.html");
	        return;
	    }
	%>
	<a href="LogoutServlet">Logout</a>
	<%!
		boolean isPrime(int no)
		{
			for(int i = 2 ; i < no ; i++)
			{
				if(no%i==0)
				{
					return false;
				}
			}
			return true;
		}
	%>

	<%
		String no1Str = 	request.getParameter("no1");
		String no2Str = 	request.getParameter("no2");
	
		int no1 = Integer.parseInt(no1Str);
		int no2 = Integer.parseInt(no2Str);
		
		for(int i=no1;i<=no2;i++)
		{
			boolean flag = isPrime(i);
			if(flag)
			{
				if(i != 1)
				{
					out.print(i+"  ");				
				}	
			}
		}
	%>
</body>
</html>
