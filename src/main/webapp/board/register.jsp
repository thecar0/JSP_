<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/resources/css/board-write.css">
</head>
<body>
	<div class="write-box">
    <h1>글쓰기</h1>

    <form action="/brd/insert" method="post" enctype="multipart/form-data">
    	<input type="hidden" name="imagefile" value="${board.imagefile }">

        <div class="form-group">
            <label>제목</label>
            <input type="text" name="title" placeholder="제목을 입력하세요">
        </div>

        <div class="form-group">
            <label>작성자</label>
            <input type="text" name="writer" value="${ses.id}" readonly>
        </div>

        <div class="form-group">
            <label>내용</label>
            <textarea name="contents" placeholder="내용을 입력하세요"></textarea>
        </div>
        
        파일첨부 : <input type="file" name="imagefile">

        <div class="btn-area">
            <div class="btn-left">
                <button type="submit" class="btn btn-submit">등록</button>
                <button type="reset" class="btn btn-reset">초기화</button>
            </div>

            <div class="btn-right">
                <a href="<%= request.getContextPath() %>/">
                    <button type="button" class="btn btn-home">HOME</button>
                </a>
            </div>
        </div>

    </form>
</div>
</body>
</html>