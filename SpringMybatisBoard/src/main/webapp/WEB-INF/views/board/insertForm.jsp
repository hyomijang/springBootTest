<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>✨ 대화형 글쓰기 스페이스 ✨</title>
<!-- jQuery -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<!-- 현대 한국 웹 표준 폰트 'Pretendard' -->
<link rel="stylesheet" as="style" crossorigin href="https://cdn.jsdelivr.net/gh/orioncactus/pretendard@v1.3.9/dist/web/static/pretendard.css" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/insertForm.css">

<script>
	$(document).ready(function() {
		var formObj = $("#boardDTO");
		
		// [연출 1] 발행하기 버튼 클릭 시 로켓 전체화면 연출 후 서브밋
		$("#btnInsert").on("click", function() {
			$(".screen-rocket-overlay").addClass("launch-active");
			
			setTimeout(function() {
				formObj.attr("action", "/board/insert");
				formObj.attr("method", "post");
				formObj.submit();
			}, 1200);
		});
		
		$("#btnList").on("click", function() {
			self.location = "/board/list";
		});

		// [연출 2] 이스터 에그: 타이틀 이모지 로켓 클릭 이벤트 (가로 비행)
		$("#easter-rocket").on("click", function() {
			var $rocket = $(this);
			if($rocket.hasClass("easter-active")) return; 
			
			$rocket.addClass("easter-active");
			
			setTimeout(function() {
				$rocket.removeClass("easter-active");
			}, 2500);
		});
	});
</script>
</head>
<body>

	<!-- 전체 화면을 스쳐 지나갈 거대 로켓 오버레이 레이어 -->
	<div class="screen-rocket-overlay">
		<div class="giant-rocket">
			🚀
			<div class="rocket-smoke-screen"></div>
		</div>
	</div>

	<!-- 전체 80vh 너비 스페이스 -->
	<div class="main-wrapper">
		
		<!-- [분리] 타이틀 제목 (이모지 바운스) / 이스터 에그용 id 추가 -->
		<h2 class="form-title">
			<span id="easter-rocket" style="cursor: pointer;">🚀<i class="smoke-particle">~~</i></span> 크리에이티브 스토리보드
		</h2>
		
		<!-- [입력칸] 글래스모피즘 아우라 카드 박스 -->
		<div class="write-card">
			<form:form modelAttribute="boardDTO" id="boardDTO">
				
				<!-- 제목 입력단 -->
				<div class="input-group">
					<label for="title">🎬 멋진 제목을 정해볼까요?</label>
					<form:input path="title" id="title" class="input-field" placeholder="시선을 사로잡는 타이틀 픽!" />
					<form:errors path="title" cssClass="error-text" />
				</div>
				
				<!-- 작성자 입력단 -->
				<div class="input-group">
					<label for="writer">지은이</label>
					<form:input path="writer" id="writer" class="input-field" placeholder="당신의 닉네임 혹은 이름 명명" />
					<form:errors path="writer" cssClass="error-text" />
				</div>
				
				<!-- 내용 입력단 -->
				<div class="input-group">
					<label for="content">✍️ 하고 싶은 이야기 보따리</label>
					<form:textarea path="content" id="content" class="input-field" placeholder="여기에 당신만의 놀라운 아이디어를 마음껏 펼쳐보세요!" />
					<form:errors path="content" cssClass="error-text" />
				</div>
				
			</form:form>
		</div>
		
		<!-- [분리] 하단 피버 타임 버튼 그룹 -->
		<div class="action-group">
			<button type="button" id="btnList" class="action-btn btn-cancel">🔙 목록확인하기 </button>
			<button type="button" id="btnInsert" class="action-btn btn-submit">⚡ 발행하기</button>
		</div>
		
	</div>

</body>
</html>