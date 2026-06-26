<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="/resources/css/style.css">
</head>
<body>
<div class="container">
    <h1>welcome To JSP World~!!</h1>
	
	<div class="auth">
        <c:if test="${ses.id eq null}">
            <a href="/user/login">로그인</a>
        </c:if>

        <c:if test="${ses.id ne null}">
            <div class="welcome">
                welcome ${ses.id} <br>
                마지막 접속일 : (${ses.lastlogin})
            </div>
            <a href="/user/logout">로그아웃</a>
            <a href="/user/modify">회원정보 수정</a>
        </c:if>
    </div>
	
	<div class="nav">
        <a href="/brd/register">글쓰기</a>
        <a href="/brd/list">리스트보기</a>
        <a href="/user/register">회원가입</a>
    </div>
	
</div>
	
	<script type="text/javascript">
		const login_msg = '<c:out value="${param.login_msg }"></c:out>';
		if(login_msg == 'notUser'){
			alert('로그인 정보가 일치하지 않습니다.');
			location.href="/";
		}
	</script>
</body>
</html>