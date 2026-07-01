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
	<h1>Board/Home</h1>
	<p>서버에서 보내준 데이터를 출력 ${serverTime}</p>

	<h3>Form Home</h3>
	<form action="/board/insert" method="post">
		<input type="submit" value="서버로전송/board/insert 전송">
	</form>
	
	<form action="/board/select"  method="get">
		<input type="submit" name="register" >
	</form>
	
	<a href="/board/select?register">/board/select?register</a>
	

</body>
</html>