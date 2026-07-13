<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html> 
<html> 

<head> 
    <meta charset="UTF-8"> 
    <title>✨ 게시판 입력성공 ✨</title>
    <link rel="stylesheet" href="https://rsms.me/inter/inter.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/insertForm2.css">
</head> 
<body> 

    <div class="notion-result-container"> 
        
        <div class="notion-callout">
            <span class="notion-callout-emoji">🔔</span>
            <div class="notion-callout-text">
                ${BoardDTO.write}의 글 작성완료
            </div>
        </div> 
        
        <a href="/board/insertForm" class="notion-link-btn">📁게시판 입력으로 돌아가기</a> 
        
    </div> 

</body> 
</html>