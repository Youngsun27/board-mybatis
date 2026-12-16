<%-- JSP 페이지 설정: 한글이 깨지지 않게 UTF-8 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%-- JSTL 태그 사용 선언 (c:out, c:if 등) --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>退会</title>
</head>
<body>
<div align="center">

    <h1>退会</h1>

    <%-- 탈퇴 폼: POST /withdraw 로 id, password 전송 (확인 창에서 취소하면 전송 안 함) --%>
    <form action="withdraw" method="post" onsubmit="return confirm('本当に退会しますか？')">
        <input type="text" name="id" placeholder="ID"><br>
        <input type="password" name="password" placeholder="パスワード"><br>
        <input type="submit" value="退会する">
    </form>

    <%-- 오류 메시지가 있을 때만 빨간 글씨로 출력 (컨트롤러가 model에 넣은 error) --%>
    <c:if test="${not empty error}">
        <p style="color:red"><c:out value="${error}" /></p>
    </c:if>

    <a href="getBoardList">一覧へ</a>

</div>
</body>
</html>