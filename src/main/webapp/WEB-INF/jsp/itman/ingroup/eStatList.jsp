<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<!doctype html>
<html lang="ko">
<head>
    <c:set var="ctx" value="${pageContext.request.contextPath}" />
    <jsp:include page="/WEB-INF/jsp/itman/_inc/title.jsp" />
    <title>직원 상태 관리</title>
    <style>
        .paging { text-align: center; margin-top: 20px; }
        .nocont { text-align: center; padding: 20px; border-bottom: 1px solid #ddd; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/jsp/itman/_inc/header.jsp" />
<div id="contents">
    <div class="tit_search">
        <h2>직원 상태 관리</h2>
        <form id="searchForm" method="get" action="${ctx}/ingroup/eStatList.do">
            <input type="hidden" name="pageIndex" value="<c:out value='${searchVO.pageIndex}'/>" />
            <p class="list_search">
                <select name="searchCondition">
                    <option value="all" <c:if test="${searchVO.searchCondition eq 'all'}">selected</c:if>>전체</option>
                    <option value="name" <c:if test="${searchVO.searchCondition eq 'name'}">selected</c:if>>상태이름</option>
                    <option value="note" <c:if test="${searchVO.searchCondition eq 'note'}">selected</c:if>>비고</option>
                </select>
                <input type="text" name="searchKeyword" value="<c:out value='${searchVO.searchKeyword}'/>" placeholder="검색어를 입력해주세요.">
                <input type="submit" class="dark_btn" value="검색" style="height:42px; width:56px; background-color: black; color:white;" />
            </p>
        </form>
    </div>
    <div class="num_list">
        <p class="total">총 <span><c:out value="${paginationInfo.totalRecordCount}"/></span>건의 결과가 있습니다.</p>
    </div>
    <p class="addContent">
        <%-- 수정 1: Controller의 새로운 URL 규칙에 맞게 경로 수정 --%>
        <a onclick="openPopup('<c:url value="/popup/state/contWriteItmState.do?groIdx=${searchVO.groIdx}"/>', 'addPopup');" class="edit">
            <span></span><span></span><span></span>
        </a>
    </p>
    <div class="Basic">
        <ul class="adminList">
            <li class="tit">
                <p class="num">No</p>
                <p class="tit">상태 이름</p>
                <p class="num">직원수</p>
                <p class="tit">비고</p>
                <p class="editDel">관리</p>
            </li>
            
            <c:choose>
                <c:when test="${fn:length(resultList) eq 0}">
                    <li class="nocont">일치하는 자료가 없습니다.</li>
                </c:when>
                <c:otherwise>
                    <c:forEach var="item" items="${resultList}" varStatus="status">
                        <li>
                            <p class="num">
                                <c:out value="${paginationInfo.totalRecordCount - (paginationInfo.currentPageNo-1)*paginationInfo.recordCountPerPage - status.index}"/>
                            </p>
                            <%-- 수정 2: VO 필드명(stName)에 맞게 수정 --%>
                            <p class="tit"><c:out value="${item.stName}"/></p>
                            <p class="num"><c:out value="${item.empCnt}"/></p>
                            <p class="tit"><c:out value="${item.slNote}"/></p>
                            <p class="editDel">
                                <%-- 수정 3: 수정/삭제 링크의 URL과 파라미터명(stIdx) 수정 --%>
                                <a onclick="openPopup('<c:url value="/popup/state/contUpdateItmState.do?stIdx=${item.stIdx}"/>', 'editPopup');" class="edit">수정</a>
                                <a onclick="openPopup('<c:url value="/popup/state/contDeleteItmState.do?stIdx=${item.stIdx}"/>', 'delPopup');" class="del">삭제</a>
                            </p>
                        </li>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
        </ul>
    </div>
    
    <div class="paging">
        <ui:pagination paginationInfo="${paginationInfo}" type="image" jsFunction="fn_egov_link_page"/>
    </div>
</div>
<jsp:include page="/WEB-INF/jsp/itman/_inc/footer.jsp" />
<script>
    function fn_egov_link_page(pageNo) {
        var form = document.getElementById('searchForm');
        form.pageIndex.value = pageNo;
        form.submit();
    }
    
    function openPopup(url, name) {
        window.open(url, name, 'width=500, height=500, status=no, toolbar=no, scrollbars=no');
    }
</script>
</body>
</html>