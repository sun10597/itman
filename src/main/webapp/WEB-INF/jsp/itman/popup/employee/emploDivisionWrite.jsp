<%-- /WEB-INF/jsp/itman/popup/employee/emploDivisionWrite.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!doctype html>
<html lang="ko">
<head>
    <jsp:include page="/WEB-INF/jsp/itman/_inc/title.jsp" />
    <title>부서 등록</title>
    <%-- 적용 CSS/JS는 상황에 맞게 추가하세요 --%>
    <%
        String ctx = request.getContextPath();
    %>
    <link rel="stylesheet" href="${ctx}/itman/css/common.css" />
    <script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
</head>
<body>
<div id="popup">
    <div class="pop_tit">
        <p class="title">정보를 입력해주세요</p>
    </div>
    <div class="pop_cont">
        <ul class="contEdit">
            <form:form id="frm" method="post" modelAttribute="divisionVO" action="${ctx}/popup/employee/emploDivisionWriteProc.do">
                <li>
                    <p class="tit">부서명 <span>*</span></p>
                    <p class="cont">
                        <form:input path="divName" placeholder="추가할 부서명을 입력해 주세요." cssClass="inputText"/>
                    </p>
                </li>
                <li>
                    <p class="tit">코드번호 <span>*</span></p>
                    <p class="cont">
                        <form:input path="divCode" placeholder="추가할 부서 코드번호를 입력해 주세요." cssClass="inputText"/>
                    </p>
                </li>
                <li>
                    <p class="tit">사용여부</p>
                    <p class="cont">
                        <form:radiobutton path="useYn" value="Y" id="yes" /><label for="yes">사용</label>
                        <form:radiobutton path="useYn" value="N" id="no" /><label for="no">사용안함</label>
                    </p>
                </li>
            </form:form>
        </ul>
        <p class="pop_btn">
            <a href="javascript:window.close();" class="del">취소</a>
            <a href="javascript:formSubmit();" class="comp">저장</a>
        </p>
    </div>
</div>
<script type="text/javascript">
    function formSubmit() {
        $("#frm").submit();
    }
</script>
</body>
</html>
