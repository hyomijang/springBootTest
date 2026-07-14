<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%-- [수정 1] 날짜 포맷팅을 위해 fmt 태그 라이브러리를 추가합니다. --%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
<title>Board</title>

<!-- 현대 한국 웹 표준 폰트 'Pretendard'로 교체하여 글쓰기 페이지와 감성 통일 -->
<link rel="stylesheet" as="style" crossorigin href="https://cdn.jsdelivr.net/gh/orioncactus/pretendard@v1.3.9/dist/web/static/pretendard.css" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/listForm.css">
<!-- jQuery 추가 (로켓 이스터 에그 작동용) -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<script>
	$(document).ready(function() {
		// 이스터 에그: 타이틀 이모지 로켓 클릭 시 타이틀 위를 일직선으로 가로지르는 애니메이션
		$("#list-rocket").on("click", function() {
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
	<div class="notion-list-wrapper">

		<div class="notion-header">
			<div class="notion-title-area">
				<!-- 이스터 에그 작동을 위한 id 및 연기 구조 추가 -->
				<span class="notion-title-icon" id="list-rocket" style="cursor: pointer;">🚀<i class="smoke-particle">~~</i></span>
				<h1 class="notion-title">자유 게시판</h1>
			</div>
			<a href="/board/insertForm" class="notion-write-btn">✍️ 새 글 작성</a>
		</div>
		<div>
		<span class = "title-text" >${msg} </span>
		</div>

		<div class="notion-table-container">
			<table class="notion-table">
				<thead>
					<tr>
						<th class="col-no">번호</th>
						<th class="col-title">제목</th>
						<th class="col-writer">작성자</th>
						<%-- [수정 2] 테이블 헤더에 '작성일' 칸을 추가합니다. --%>
						<th class="col-date">작성일</th>
					</tr>
				</thead>
				<tbody>
					<c:if test="${empty boardList}">
						<%-- [수정 3] 칸이 4개로 늘어났으므로 colspan을 3에서 4로 변경합니다. --%>
						<tr>
							<td colspan="4" class="notion-empty-row">등록된 게시글이 없습니다.</td>
						</tr>
					</c:if>

					<c:forEach var="board" items="${boardList}">
						<tr
							onclick="location.href='/board/select?boardNo=${board.boardNo}'">
							<td class="col-no">${board.boardNo}</td>
							<td class="col-title"><span class="title-text">${board.title}</span>
							</td>
							<!-- 원본에 누락된 오타(.notion-badge-bg 대신 클래스명 writer-badge로 매핑되어있던 부분)를 
							     새 테마에 맞추어 완벽하게 스타일링했습니다. -->
							<td class="col-writer"><span class="writer-badge">${board.writer}</span>
							</td>
							<%-- [수정 4] 실제 데이터가 나오는 칸에 날짜(regDate)를 추가합니다. --%>
							<td class="col-date"><span class="date-text"> <fmt:formatDate
										value="${board.regDate}" pattern="yyyy-MM-dd HH:mm:ss" />
							</span></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>

	</div>
</body>
</html>