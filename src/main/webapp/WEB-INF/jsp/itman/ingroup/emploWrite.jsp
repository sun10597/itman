<%-- /WEB-INF/jsp/itman/ingroup/emploWrite.jsp --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<!doctype html>
<html lang="ko">
<head>
    <jsp:include page="/WEB-INF/jsp/itman/_inc/title.jsp" />
    <title>ITMAN 직원 등록</title>
</head>
<body>
<jsp:include page="/WEB-INF/jsp/itman/_inc/header.jsp" />

<div id="contents">
    <div class="tit_search">
        <h2>직원 관리</h2>
    </div>
    
    <%-- 폼 데이터는 컨트롤러의 emploWriteProc.do URL로 전송됩니다. --%>
    <form id="writeForm" name="writeForm" method="post" action="<c:url value='/ingroup/emploWriteProc.do'/>">
        <%-- 현재 그룹 ID를 hidden 값으로 함께 전송합니다. --%>
        <input type="hidden" name="groIdx" value="<c:out value='${groIdx}'/>" />

        <ul class="adminView Write">
            <li>
                <p class="tit">사번 <span>*</span></p>
                <p class="cont"><input type="text" id="empNum" name="empNum" placeholder="사번을 입력해주세요"></p>
            </li>
            <li>
                <p class="tit">이름 <span>*</span></p>
                <p class="cont"><input type="text" id="empName" name="empName" placeholder="이름을 입력해주세요"></p>
            </li>
            <li>
                <p class="tit">이메일</p>
                <p class="cont"><input type="text" id="empMail" name="empMail" placeholder="이메일을 입력해주세요"></p>
            </li>
            <li>
                <p class="tit">휴대폰</p>
                <p class="cont"><input type="text" id="empTel" name="empTel" placeholder="휴대폰번호를 입력해주세요"></p>
            </li>
            <li>
                <p class="tit">부서 <span>*</span></p>
                <p class="cont">
                    <select id="divIdx" name="divIdx">
                        <option value="">부서를 선택해주세요.</option>
                        <%-- 컨트롤러에서 전달받은 divisionList를 반복하여 option을 생성합니다. --%>
                       <%-- <c:forEach var="div" items="${divisionList}">
                            <option value="${div.divIdx}">${div.divName}</option>
                        </c:forEach>  --%>
                    </select>
                </p>
                <p class="edit"><a href="javascript:openPopup('<c:url value='/popup/emploDivisionWrite.do?groIdx=${groIdx}'/>');">부서 추가</a></p>
            </li>
            <li>
                <p class="tit">직위 <span>*</span></p>
                <p class="cont">
                    <select id="posIdx" name="posIdx">
                        <option value="">직위를 선택해주세요.</option>
                        <%-- 컨트롤러에서 전달받은 positionList를 반복하여 option을 생성합니다. --%>
                        <c:forEach var="pos" items="${positionList}">
                            <option value="${pos.posIdx}">${pos.posName}</option>
                        </c:forEach>
                    </select>
                </p>
                <p class="edit"><a href="javascript:openPopup('<c:url value='/popup/emploPositionWrite.do?groIdx=${groIdx}'/>');">직위 추가</a></p>
            </li>
            <li>
                <p class="tit">상태 <span>*</span></p>
                <p class="cont">
                    <select id="empStIdx" name="empStIdx">
                        <option value="">상태를 선택해주세요.</option>
                        <%-- 컨트롤러에서 전달받은 stateList를 반복하여 option을 생성합니다. --%>
                        <c:forEach var="st" items="${stateList}">
                            <option value="${st.empStIdx}">${st.empStName}</option>
                        </c:forEach>
                    </select>
                </p>
                <p class="edit"><a href="javascript:openPopup('<c:url value='/popup/emploStateWrite.do?groIdx=${groIdx}'/>');">상태 추가</a></p>
            </li>
        </ul>
    </form>	
    
    <p class="pagebtn">
        <a href="<c:url value='/ingroup/emploList.do?groIdx=${groIdx}'/>" class="del">취소</a>
        <a href="javascript:fn_submit();" class="comp">등록</a>
    </p>
</div>

<jsp:include page="/WEB-INF/jsp/itman/_inc/footer.jsp" />

<script type="text/javascript">
// 폼 제출 유효성 검사 함수
function fn_submit() {
    if ($("#empNum").val().trim() === "") {
        alert("사번을 입력해주세요.");
        $("#empNum").focus();
        return;
    }
    if ($("#empName").val().trim() === "") {
        alert("이름을 입력해주세요.");
        $("#empName").focus();
        return;
    }
    if ($("#divIdx").val() === "") {
        alert("부서를 선택해주세요.");
        return;
    }
    if ($("#posIdx").val() === "") {
        alert("직위를 선택해주세요.");
        return;
    }
    if ($("#empStIdx").val() === "") {
        alert("상태를 선택해주세요.");
        return;
    }

    // 모든 유효성 검사 통과 시 폼 제출
    $("#writeForm").submit();
}

// 팝업에서 부서 추가 완료 후 호출되는 부모창 함수
function reloadDivisionList() {
    // 가장 단순한 방식: 페이지 전체 새로고침
    location.reload();

    // 필요하면 AJAX로 부서 select만 부분 갱신 가능
}

// 팝업창 열기 함수
function openPopup(url) {
    window.open(url, 'popupWindow', 'width=500, height=335, status=no, toolbar=no, scrollbars=no');
}
</script>

</body>
</html>