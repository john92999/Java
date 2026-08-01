<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>JSP Web Application</title>
</head>
<body>
<h1>JSP Web App to generate Dynamic Response</h1>
<%@ page import="java.util.Date" %>

<%

String name = request.getParameter("uname");
String ucity = request.getParameter("ucity");

Date date = new Date();

out.println("Hello" + name); // The reference outpout given by servlet will be as OUT
out.println("I know you're from" + ucity);

%>
<h1><%= date %></h1>
<h2><%= date %>></h2>
</body>
</html>


//If we want to have any import statement we have to import using page import
//JSP is faster than servlet
