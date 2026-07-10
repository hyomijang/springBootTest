<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<html>
<head>
    <title>Board</title>
    <!-- 글쓰기 / 목록 스페이스와 완벽한 통일감을 위해 Pretendard 폰트 적용 -->
    <link rel="stylesheet" as="style" crossorigin href="https://cdn.jsdelivr.net/gh/orioncactus/pretendard@v1.3.9/dist/web/static/pretendard.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/selectForm.css">
    
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script>
        $(document).ready(function() {
            // 이스터 에그: 상단 거대 문서 이모지 클릭 시 입체적으로 회전하며 튕기는 효과
            $("#detail-icon").on("click", function() {
                var $icon = $(this);
                if($icon.hasClass("icon-spin-active")) return;
                
                $icon.addClass("icon-spin-active");
                
                setTimeout(function() {
                    $icon.removeClass("icon-spin-active");
                }, 1000); // 1초 후 원상복구 (재클릭 가능)
            });
        });
    </script>
</head>

<body>
    <div class="notion-detail-wrapper">

        <!-- 메인 본문 내용을 담을 하이퍼 모던 글래스모피즘 카드 -->
        <div class="detail-glass-card">

            <div class="notion-page-header">
                <!-- 이스터 에그 타겟 지정 -->
                <span class="notion-page-icon" id="detail-icon" style="cursor: pointer;">📄</span>
                <h1 class="notion-page-title">${boardDTO.title}</h1>
            </div>

            <div class="notion-properties">
                <div class="notion-property-row">
                    <div class="property-label">👤 작성자</div>
                    <div class="property-value">
                        <span class="writer-badge">${boardDTO.writer}</span>
                    </div>
                </div>
                <div class="notion-property-row">
                    <div class="property-label">📅 작성일</div>
                    <div class="property-value">
                        <span class="date-text">
                            <fmt:formatDate value="${boardDTO.regDate}" pattern="yyyy-MM-dd HH:mm"/>
                        </span>
                    </div>
                </div>
                <div class="notion-property-row">
                    <div class="property-label">🔢 글번호</div>
                    <div class="property-value-no">${boardDTO.boardNo}</div>
                </div>
            </div>

            <div class="notion-content-area">
                ${boardDTO.content}
            </div>

            <div class="notion-action-group">
                <div class="left-actions">
                    <a href="/board/list" class="notion-btn list-btn">📁 목록으로</a>
                </div>
                <div class="right-actions">
                    <a href="/board/updateform?boardNo=${boardDTO.boardNo}" class="notion-btn edit-btn">✍️ 수정</a>
                    <a href="/board/delete?boardNo=${boardDTO.boardNo}" class="notion-btn delete-btn" onclick="return confirm('정말 삭제하시겠습니까?');">🗑️ 삭제</a>
                </div>
            </div>

        </div>

    </div>
</body>
</html>