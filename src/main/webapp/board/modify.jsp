<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/resources/css/board-edit.css">
</head>
<body>

<div class="edit-box">
    <h1>게시글 수정</h1>

    <form action="/brd/update" method="post" enctype="multipart/form-data">

        <div class="form-group">
            <label>번호</label>
            <input type="text" name="bno" value="${board.bno}" readonly>
        </div>

        <div class="form-group">
            <label>제목</label>
            <input type="text" name="title" value="${board.title}">
        </div>

        <div class="form-group">
            <label>작성자</label>
            <input type="text" name="writer" value="${board.writer}" readonly>
        </div>

        <div class="form-group">
            <label>작성일</label>
            <span>${board.regdate}</span>
        </div>

        <div class="form-group">
            <label>수정일</label>
            <span>${board.moddate}</span>
        </div>

        <div class="form-group">
            <label>내용</label>
            <img alt="" src="/_fileUpload/${board.imagefile }">
            <textarea name="contents">${board.contents}</textarea>
        </div>
		
		파일첨부 : <input type="file" name="newfile">
		
        <div class="btn-area">
            <button type="submit" class="btn btn-submit">수정</button>
            <a href="/brd/detail?bno=${board.bno}">
                <button type="button" class="btn btn-cancel">취소</button>
            </a>
        </div>

    </form>
</div>
</body>
</html>