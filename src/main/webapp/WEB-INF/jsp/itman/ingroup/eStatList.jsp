
<!-- php $page_num_depth_01 = 8; 

    include "../_inc/dbconn.php";

	/** group 불러오기 */
	session_start();
    $group = $_SESSION['group'];
	$search = $_GET['search'];
	$state_count_sql = ""; 

	/** 페이지네이션  */
	$page_per_result = 10;
	$page = 1;
	if($_GET['page'] !== null){
		$page = $_GET['page'];
	}

	/** 검색 */
	$sql = "SELECT *,(SELECT count(*) FROM ITM_EMPLOYE WHERE GRO_IDX = IES.GRO_IDX AND EMP_ST_IDX = IES.EMP_ST_IDX AND DEL_YN = 'N') AS EMP_CNT FROM ITM_EMP_STATE IES WHERE GRO_IDX = $group AND DEL_YN = 'N'";

	if (empty($search)) {
		$sql .= " ORDER BY EMP_ST_IDX DESC";
	}
	else if ($search == 'all') {
		$sql .= " AND (EMP_ST_NAME LIKE '%$_GET[like]%' OR SL_NOTE LIKE '%$_GET[like]%') ORDER BY EMP_ST_IDX DESC";
	}
	else if ($search == 'name') {
		$sql .= " AND EMP_ST_NAME LIKE '%$_GET[like]%' ORDER BY EMP_ST_IDX DESC";
	}
	else if ($search == 'note') {
		$sql .= " AND SL_NOTE LIKE '%$_GET[like]%' ORDER BY EMP_ST_IDX DESC";
	}
	$count = queryCount($sql);
	
	$total_page = ceil($count/$page_per_result);

	if($total_page == 0){
		$total_page = 1;
	}
	
	$page_start= ($page-1)*$page_per_result;

	$sql .= " LIMIT $page_start, $page_per_result ";
	$query = mysqli_query($dbconn, $sql);

	function staToAssetCount($emp_st_idx){	
		$emp_count_sql = "SELECT count(*) FROM ITM_EMPLOYE WHERE GRO_IDX = '{$group}' AND EMP_ST_IDX = '{$emp_st_idx}' AND DEL_YN = 'N' ";
		$emp_count_query = mysqli_query($dbconn, $emp_count_sql);
		$result = mysqli_fetch_array($emp_count_query);
		return $result[0];
	} -->
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!doctype html>
<html lang="ko">
<head>
<%@include file="../_inc/title.jsp"%>
</head>
<body>
<%@include file="../_inc/header.jsp"%>
	<div id="contents">
		<div class="tit_search">
			<h2>직원 상태 관리</h2>
			<form id="search" method="get" action="eStatList.do">
			<p class="list_search">
				<select name="search">
					<option value="all" ${param.search == 'all' ? 'selected' : ''}>전체</option>
        			<option value="name" ${param.search == 'name' ? 'selected' : ''}>상태이름</option>
        			<option value="note" ${param.search == 'note' ? 'selected' : ''}>비고</option>
                </select>
                    <input type="text" name="like" value="${param.like}" placeholder="검색어를 입력해주세요." />
					<input type="submit" class="dark_btn" value="검색" style="height:42px; width:56px; background-color: black; color:white;"></input>
			</p>
		</div>
</form>

		<div class="num_list">
			<p class="total">총 <span>${count}</span>건의 결과가 있습니다.</p>
		</div>

		<!-- 글쓰기 버튼-->
		<p class="addContent">
        	<a href="javascript:window.open('../popup/contWriteItmEmpState.jsp', 'EditPopUp', 'width=500, height=500, ...')" class="edit">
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
			<c:forEach var="row" items="${list}">
    			<li>
        			<p class="num">${row.EMP_ST_CODE}</p>
        			<p class="tit">${row.EMP_ST_NAME}</p>
        			<p class="num">${row.EMP_CNT}</p>
        			<p class="tit">${row.SL_NOTE}</p>
        			<p class="editDel">
           			<a href="javascript:window.open('../popup/contWriteEmpState.jsp?idx=${row.EMP_ST_IDX}', ...)" class="edit">수정</a>
           			<a href="javascript:window.open('../popup/contEmpDel.jsp?idx=${row.EMP_ST_IDX}', ...)" class="del">삭제</a>
        			</p>
    			</li>
			</c:forEach>			
            <c:if test="${empty list}">
    			<div style="text-align:center; margin-top:20px;">
        			일치하는 자료가 없습니다.
    			</div>
			</c:if>
		</ul>
	</div>
	<p class="paging">
	    <a href="eStatList.do?page=1&search=${param.search}&like=${param.like}" class="prev end"><img src="../_img/first.png" alt="맨처음" /></a>
		<a href="eStatList.do?page=${page - 1}&search=${param.search}&like=${param.like}" class="prev"><img src="../_img/prev.png" alt="이전으로" /></a>
		<a href="eStatList.do?page=${page + 1}&search=${param.search}&like=${param.like}" class="next"><img src="../_img/next.png" alt="다음으로" /></a>
		<a href="eStatList.do?page=${totalPage}&search=${param.search}&like=${param.like}" class="next end"><img src="../_img/last.png" alt="맨마지막" /></a>
	</p>
</div>
<%@include file="../_inc/footer.jsp"%>
</body>
</html>