<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Registration Page</title>
</head>
<body>

	<a href="readRegistration">List registration</a>
	
	<a> RegisterList </a>
	<h2>Registration Page</h2>
	<form action="registrationController" method="post">
		<pre>
			Name <input type="text" name="name"/>
			Course <input type="text" name="course"/>
			Email <input type="text" name="email"/>
			Mobile <input type="text" name="mobile"/>
			<input type="submit" value="register"/>
		</pre>
	</form>
	
	<%	
		if(request.getAttribute("message")!=null){
			out.println(request.getAttribute("message"));
		}
	
	%>
	
</body>
</html>