<?xml version="1.0" encoding="UTF-8" ?>

<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<title>Nakshi'--Home Page</title>
</head>
<body>


		<h1>Hello Nakshi</h1>	
		<% 
			String tableValue = printTable(100);
		%>	
		
			<%= tableValue %> 
		<%!
			String printTable(int no)
			{
				StringBuilder tableValue=new StringBuilder();
				for(int i = 1 ; i<=10 ; i++)
				{
					tableValue.append(no+" * " + i+" = " + (no*i)+"<br>");
				}
				return tableValue.toString();
			}
		%>
</body>
</html>
