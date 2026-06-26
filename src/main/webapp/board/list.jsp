<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/resources/css/board-list.css">
</head>
<body>
<div class="list-box">
    
    <div class="list-header">
    	
    	<h1>전체 게시글(${ph.totalCount })</h1>
    	
    	<div>
            <form action="/brd/list" method="get">
				<select name="type">
					<option>Choose...</option>
					<option value="t"> title </option>
					<option value="w"> writer </option>
					<option value="c"> contents </option>
					<option value="twc"> ALL </option>
				</select>  
					
				<input type="text" name="keyword" placeholder="keyword...">          		
            	
            	<!-- /brd/list => parameter (pageNo, qty) -->
            	<input type="hidden" name="pageNo" value="1">
            	<input type="hidden" name="qty" value="10">
            	<button type="submit">검색</button>
            </form>
		</div>
    	
    	<div class="header-btns">
        	<a href="/"><button class="btn-home">HOME</button></a>
    	</div>
	
	</div>
    
    <c:forEach items="${list}" var="board">
        
        <div class="post-item">
            <div class="post-title">
                <a href="/brd/detail?bno=${board.bno}">
                   	${board.title}
                	<!-- 썸네일 이미지 표시 -->
                	<img alt="" src="/_fileUpload/th_${board.imagefile }">
                </a>
            </div>

            <div class="post-meta">
                <span>No. ${board.bno}</span>
                <span>작성자: ${board.writer}</span>
                <span>작성일: ${board.regdate}</span>
            </div>
        </div>
    </c:forEach>
</div>

<div>
	<c:if test="${ph.prev }">
		<a href="/brd/list?pageNo=${ph.startPage-1 }&qty=${10}&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}"> < </a>
	</c:if>
	
	<c:forEach begin="${ph.startPage }" end="${ph.endPage }" var="i">
		<a href="/brd/list?pageNo=${i }&qty=${10}&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}">${i }</a>
	</c:forEach>
	
	<c:if test="${ph.next }">
		<a href="/brd/list?pageNo=${ph.endPage+1 }&qty=${10}&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}"> > </a>
	</c:if>
</div>

</body>
</html>