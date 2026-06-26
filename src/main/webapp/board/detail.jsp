<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/resources/css/board-detail.css">
</head>
<body>
<div class="detail-box">

    <div class="detail-title">
        ${board.title}
    </div>

    <div class="detail-meta">
        <span>번호: ${board.bno}</span>
        <span>작성자: ${board.writer}</span>
        <span>작성일: ${board.regdate}</span>
        <c:if test="${board.moddate ne null}">
            <span>수정일: ${board.moddate}</span>
        </c:if>
    </div>
    

    <div class="detail-content">
    <img alt="" src="/_fileUpload/${board.imagefile }">
        ${board.contents}
    </div>

    <div class="btn-area">
        <div class="btn-left">
            <a href="/brd/list">
                <button class="btn btn-list">리스트</button>
            </a>
        </div>

        <c:if test="${ses.id eq board.writer}">
            <div class="btn-right">
                <a href="/brd/modify?bno=${board.bno}">
                    <button class="btn btn-edit">수정</button>
                </a>
                <a href="/brd/delete?bno=${board.bno}">
                    <button class="btn btn-delete">삭제</button>
                </a>
            </div>
        </c:if>
    </div>
</div>
   
    <!-- comment line  readonly="readonly" -->
    <div>
    	<h3>댓글 입력</h3>
    	<input type="text" id="cmtWriter" value="${ses.id }" placeholder="writer..."> <br>
    	<textarea rows="5" cols="30" id="cmtText" placeholder="Add Comment..."></textarea>
    	<button type="button" id="cmtAddBtn">post</button>
    </div>
    
    <!-- comment print line -->
    <div id="commentLine">
    	<div>cno, bno, writer, regdate</div>
    	<div>
    		<input type="text" value="contents...">
    		<button type="button" class="btn btn-edit">수정</button>
    		<button type="button" class="btn btn-delete">삭제</button>
    	</div>
    </div>
    <script type="text/javascript">
    	const bno = `<c:out value="${board.bno}" />`
    	const id = `<c:out value="${ses.id}" />`
    </script>
    <script type="text/javascript" src="/resources/boardDetails_comment.js"></script>
	
	<script type="text/javascript">
		printCommentList(bno);
	</script>
</body>
</html>