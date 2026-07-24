<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Successfully Register</title>
</head>
<body>
<h1><marquee>Register successful</marquee></h1>
<%String name=(String)session.getAttribute("name");%>
<h2>Congratulations! MR<%=name %> you have Register successful</h2>
</body>
</html>