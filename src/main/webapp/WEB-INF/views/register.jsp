<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register Here </title>
</head>
<body>
<h2>Welcome User Name : ${name}</h2>
<h2> Register Here </h2>
<form action="register"  method="post">
	<div>
		<label>Student Id : </label>
		<input type="number" name="sid" required="required">
	</div>
	<div>
		<label>Student Name : </label>
		<input type="text" name="name" required="required">
	</div>
	<div>
		<label>Student Email : </label>
		<input type="email" name="email" required="required">
	</div>
	<div>
		<label>Student Course : </label>
		<input type="text" name="course" required="required">
	</div>
	<input type="submit" value="Register">
</form>
<br>
<a href="view">View All Existing Students </a>
</body>
</html>