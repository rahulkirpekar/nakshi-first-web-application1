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
	<form action="process.jsp">
		<table>
			<tr>
				<td>No1 : </td>
				<td><input type="text" name="no1"/></td>
			</tr>
			<tr>
				<td>No2 : </td>
				<td><input type="text" name="no2"/></td>
			</tr>
			<tr>
				<td></td>
				<td><input type="submit"/></td>
			</tr>
		</table>	
	</form>
</body>
</html>
