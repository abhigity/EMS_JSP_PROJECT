<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<title>Employee Login Page</title>
</head>
<body>
	<h2>Course Registration Data</h2>
	
	<table>
		<tr>
			<th>Id</th>
			<th>Name</th>
			<th>Course</th>
			<th>Email</th>
			<th>Mobile</th>
		</tr>
		
		<%
			ResultSet result =(ResultSet)request.getAttribute("registrations");
			while(result.next()){%>
			<tr>
			<td>
				<%=result.getInt(1)%>
			</td>
			<td>
				<%=result.getString(2)%>
			</td>
			<td>
				<%=result.getString(3)%>
			</td>
			<td>
				<%=result.getString(4)%>
			</td>
			<td>
				<%=result.getString(5)%>
			</td>
		</tr>
		<%} %>	
	</table>
</body>
</html>