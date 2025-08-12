<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <title>알림</title>
</head>
<body>
    <script type="text/javascript">
        <c:if test="${not empty msg}">
            alert("<c:out value='${msg}' escapeXml='true'/>");
        </c:if>
        
        // 이전 페이지로 돌아갑니다.
        history.go(-1);
    </script>
</body>
</html>