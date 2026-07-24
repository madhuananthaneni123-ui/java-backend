<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Failure</title>
</head>
<body>
<h1>Failed to responsed</h1>
<%String name=(String)session.getAttribute("name");%>
<h2>Congratulations! MR<%=name %> you have Register failed</h2>
</body>
</html>