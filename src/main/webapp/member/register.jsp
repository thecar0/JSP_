<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>회원가입 페이지</h1>
	
	<form action="/user/insert" method="post">
		ID : <input type="text" name="id" placeholder="id..."><br>
		PASSWORD : <input type="password" name="pw" placeholder="pw..."><br>
		EMAIL : <input type="text" name="email" placeholder="test@test.com..."><br>
		PHONE : <input type="text" name="phone" placeholder="000-0000-0000..."><br>
	
		<button type="submit">회원가입</button>
	</form>
	
	<a href="/">HOME</a>		
</body>
</html>