<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script type="text/javascript">
        $(document).ready(function() {
            
            // 1. 일반 POST 요청 버튼 이벤트
            $("#postBtn").on("click", function() {
                var boardDToArray = [
                    {boardNo: "01", title: "pw01"},
                    {boardNo: "01", title: "pw01"},
                   
                ]; // <-- 기존 코드에 있던 중괄호 복합 오타('};') 수정

                $.ajax({
                    type : "post",
                    url : "/test/gohome3",
                    data : JSON.stringify(boardDToArray),
                    contentType : "application/json; charset=utf-8",
                    success : function(result) {
                        console.log("result: " + result);
                        if (result === "SUCCESS") {
                            alert("SUCCESS");
                        }
                    } 
                }); 
            }); 
            
        }); // <-- $(document).ready의 닫는 괄호 추가 및 깨진 글자 '다.' 제거
    </script>
</head>
<body>
<h1>Ajax Home</h1>

<div>
    <button id="postBtn">데이타 전송(post) BoardDTO 객체배열 전송</button>
</div>
</body>
</html>