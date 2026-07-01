<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>post home</h1>
	<p>서버에서 보내준 데이터를 출력 ${serverTime}</p>


	<form action="/test/gohome2" method="post" enctype="multipart/form-data">
		<input type="file" name="picture"><br>
		<input type="file" name="picture"><br>
		<input type="submit" value="/test/gohome2"> <br>
	

</body>
</html>