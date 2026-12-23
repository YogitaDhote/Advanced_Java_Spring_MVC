<%@page import="com.cdac.Student"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registered Students</title>
</head>
<body>
<h2>Registered Students</h2>

<%
	ArrayList<Student> list = (ArrayList<Student>) request.getAttribute("students");
	if (list != null && !list.isEmpty()) {
%>
	<table border="1" cellpadding="5">
		<tr>
			<th>Student Id</th>
			<th>Student Name</th>
			<th>Student Email</th>
			<th>Student Course</th>
		</tr>
		<%
			for (Student s : list) {
		%>
		<tr>
			<td><%= s.getSid() %></td>
			<td><%= s.getName() %></td>
			<td><%= s.getEmail() %></td>
			<td><%= s.getCourse() %></td>
		</tr>
		<%
			}
		%>
	</table>
<%
	} else {
%>
	<h3>No Record Found!</h3>
<%
	}
%>

<br>
<a href="register">+ Add New Student</a>
</body>
</html>
