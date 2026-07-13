<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<script type="text/javascript">
// 깃 마커를 지우고, ready 함수를 정상적으로 1개만 열었습니다.
$(document).ready(function() {

	$("#sendFile").on("change", function(event) {
		console.log("change");
		
		var files = event.target.files;
		var file = files[0];
		console.log(file);
		
		var formData = new FormData();
		formData.append("file", file);
		
		$.ajax({
			type : "post",
			url : "/test/gohome4",
			data : formData,
			dataType : 'text',
			processData : false,
			contentType : false,
			success : function(data) {
				alert(data);
			}
		});
	});

}); // 열린 개수에 맞게 괄호 짝을 맞춰 마감했습니다.
</script>
</head>
<body>

	<div>
		<input type="file" id="sendFile">
	</div>
</body>
</html>