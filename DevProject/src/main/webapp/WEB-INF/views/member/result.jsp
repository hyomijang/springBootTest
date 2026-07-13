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

	<h1>result  RedirectAttributes </h1>
	<p>서버에서 보내준 데이터를 출력 ${serverTime}</p>
	<p> userId =${member.userId}</p>
	<p>password =${member.password}
<%-- 	<p>userId =${userId}</p> --%>
	
	<%-- <c:forEach   var="member"  items="${list}">
	<p> userId =${member.userId}</p>
	<p>password =${member.password}</p>
	<p>userName =${member.userName}</p>
	<hr>
	</c:forEach> --%>


		

</body>
</html>