<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>ITMAN 직위 등록</title>
    <%-- <c:url> 태그를 사용하여 올바른 경로를 생성합니다. --%>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/base.css'/>">
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/layout.css'/>">
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/popup.css'/>">
    <script src="<c:url value='/js/jquery-1.11.2.min.js'/>"></script>
</head>
<body>
    <div id="popup">
        <div class="pop_tit">
            <p class="title">정보를 입력해주세요</p>
        </div>
        <div class="pop_cont">
            <%-- 
                - modelAttribute="positionVO": 컨트롤러에서 모델에 담아 보낸 객체 이름과 일치시킵니다.
                - action: <c:url>을 사용하여 URL 경로를 생성하는 것이 표준적인 방법입니다.
            --%>
            <form:form modelAttribute="positionVO" id="frm" method="post" action="${pageContext.request.contextPath}/popup/employee/emploPositionWriteProc.do">
                <%-- 
                    Controller에서 positionVO 객체의 groIdx 필드에 값을 미리 설정해두면,
                    JSP에서는 path만 지정해도 자동으로 hidden input이 생성됩니다.
                --%>
                <form:hidden path="groIdx" />

                <ul class="contEdit">
                    <li>
                        <p class="tit">직위이름 <span>*</span></p>
                        <p class="cont"><form:input path="posName" placeholder="직위명을 입력해 주세요." cssClass="full-width" /></p>
                    </li>
                    <li>
                        <p class="tit">코드번호 <span>*</span></p>
                        <p class="cont"><form:input path="posCode" placeholder="직위 코드번호를 입력해 주세요." cssClass="full-width" /></p>
                    </li>
                </ul>
                <p class="pop_btn">
                    <a href="javascript:window.close();" class="del">취소</a>
                    <a href="javascript:formSubmit();" class="comp">저장</a>
                </p>
            </form:form>
        </div>
    </div>
    <script>
        function formSubmit() {
            // <form:input path="posName" />은 id="posName"을 자동으로 생성합니다.
            if (document.getElementById('posName').value.trim() === '') {
                alert('직위이름을 입력해주세요.');
                return;
            }
            if (document.getElementById('posCode').value.trim() === '') {
                alert('코드번호를 입력해주세요.');
                return;
            }
            document.getElementById('frm').submit();
        }
    </script>
</body>
</html>