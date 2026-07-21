<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Responsive Web Development</h1>
<%@ page import="java.util.Date"

%>
<%!
int age=18;
	

	%>
<%
	String name=request.getParameter("name");
	String co=request.getParameter("country"); 
	Date da=new Date();
	out.println("Hello"+ name);
	out.println("You are from"+ co+"this country");
%>
<h1><%= da %></h1>
<h2><%= co %></h2>
</body>
</html>