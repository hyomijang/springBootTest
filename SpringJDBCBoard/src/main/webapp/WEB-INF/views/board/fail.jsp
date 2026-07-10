<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html> 
<html> 

<head> 
    <meta charset="UTF-8"> 
    <title>✨ 게시판 입력실패 ✨</title>
    <link rel="stylesheet" href="https://rsms.me/inter/inter.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/insertForm3.css">
    <!-- jQuery 호출 (이스터 에그 동작용) -->
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script>
        $(document).ready(function() {
            // 이스터 에그: 경고 이모지 클릭 시 젤리처럼 통통 튀는 애니메이션 작동
            $("#fail-emoji").on("click", function() {
                var $emoji = $(this);
                if($emoji.hasClass("bounce-active")) return;
                
                $emoji.addClass("bounce-active");
                
                setTimeout(function() {
                    $emoji.removeClass("bounce-active");
                }, 1000); // 1초 후 클래스 제거해 재클릭 가능하게 설정
            });
        });
    </script>
</head> 
<body> 

    <div class="notion-result-container"> 
        
        <div class="notion-callout">
            <!-- 실패 경고 이모지로 변경 및 이스터에그 id 부여 -->
            <span class="notion-callout-emoji" id="fail-emoji" style="cursor: pointer;">🚨</span>
            <div class="notion-callout-text">
                글 작성에 실패했습니다. 입력 값을 다시 확인해 주세요.
            </div>
        </div> 
        
        <a href="/board/insertForm" class="notion-link-btn">📁 게시판 입력으로 돌아가기</a> 
        
    </div> 

</body> 
</html>