<%-- JSP 페이지 설정: 한글이 깨지지 않게 UTF-8 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%-- JSTL 태그 사용 선언 (c:out, c:if 등) --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>会員登録</title>
</head>
<body>
<div align="center">

    <h1>会員登録</h1>

    <%-- 회원가입 폼: POST /register 로 id, password, name 전송 → AccountController.register() --%>
    <form action="register" method="post">
        <%-- maxlength = DB 크기 VARCHAR2(8), required = 빈칸이면 전송 안 됨 --%>
        <input type="text" name="id" placeholder="ID（8文字以内）" maxlength="8" required><br>
        <input type="password" name="password" placeholder="パスワード（8文字以内）" maxlength="8" required><br>
        <%-- VARCHAR2(20) 바이트 → 한글 약 6자 (DB 문자셋에 따라 다름) --%>
        <input type="text" name="name" placeholder="名前" maxlength="6" required><br>
        <input type="submit" value="登録">
    </form>

    <%-- 오류 메시지가 있을 때만 빨간 글씨로 출력 (컨트롤러가 model에 넣은 error) --%>
    <c:if test="${not empty error}">
        <p style="color:red"><c:out value="${error}" /></p>
    </c:if>

    <%-- 로그인 화면 링크 --%>
    <a href="login">ログイン</a>

</div>
</body>
</html>