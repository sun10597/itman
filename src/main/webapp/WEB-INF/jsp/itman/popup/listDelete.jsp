<%-- /WEB-INF/jsp/itman/popup/listDelete.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="ko">
<head>
    <jsp:include page="../_inc/title.jsp" />
    <title>삭제 확인</title>
</head>
<body>
    <div id="popup">
        <div class="pop_tit">
            <p class="title">삭제하시겠습니까?</p>
        </div>
        <div class="pop_cont">

            <%-- Position(직위) 삭제 폼 --%>
            <c:if test="${not empty posIdx}">
                <form method="POST" id="delForm" action="<c:url value="/popup/position/deletePositionProc.do"/>">
                    <ul class="contEdit">
                        <li>
                            <p class="tit">삭제 사유</p>
                            <p class="cont"><input type="text" name="delReason" placeholder="삭제 사유를 입력하세요." /></p>
                        </li>
                    </ul>
                    <input type="hidden" name="posIdx" value="<c:out value='${posIdx}'/>" />
                    
                    <p class="pop_btn">
                        <a href="javascript:window.close();" class="del">취소</a>
                        <a href="javascript:$('#delForm').submit();" class="comp">삭제</a>
                    </p>
                </form>
            </c:if>

            <%-- State(상태) 삭제 폼 --%>
            <c:if test="${not empty stIdx}">
                <form method="POST" id="delForm" action="<c:url value="/popup/state/deleteStateProc.do"/>">
                    <ul class="contEdit">
                        <li>
                            <p class="tit">삭제 사유</p>
                            <p class="cont"><input type="text" name="delReason" /></p>
                        </li>
                    </ul>
                    <input type="hidden" name="stIdx" value="<c:out value='${stIdx}'/>" />
                    
                    <p class="pop_btn">
                        <a href="javascript:window.close();" class="del">취소</a>
                        <a href="javascript:$('#delForm').submit();" class="comp">삭제</a>
                    </p>
                </form>
            </c:if>

        </div>
    </div>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</body>
</html>