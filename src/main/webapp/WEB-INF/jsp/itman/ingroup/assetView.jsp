<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%--
<?php
    include("../_inc/dbconn.php");
    
	session_start();
    $group = $_SESSION['group'];

	$src = "";
    $sql = "SELECT * FROM ITM_ASSET WHERE ASS_IDX={$_GET['ASS_IDX']}";
    $result = mysqli_query($dbconn, $sql);
    $row = mysqli_fetch_array($result);

    $ITM_ASSET_CATEGORY = "SELECT * FROM ITM_ASSET_CATEGORY WHERE ASS_CAT_IDX={$row['ASS_CAT_IDX']}";
    $ITM_ASSET_CATEGORY_result = mysqli_query($dbconn, $ITM_ASSET_CATEGORY);
    $ITM_ASSET_CATEGORY_row = mysqli_fetch_array($ITM_ASSET_CATEGORY_result);

    $STA_IDX = "SELECT * FROM ITM_STATE WHERE STA_IDX={$row['STA_IDX']}";
    $STA_IDX_result = mysqli_query($dbconn, $STA_IDX);
    $STA_IDX_row = mysqli_fetch_array($STA_IDX_result);

    $ITM_EMPLOYEE = "SELECT * FROM ITM_EMPLOYE WHERE EMP_IDX={$row['EMP_IDX']}";
    $ITM_EMPLOYEE_result = mysqli_query($dbconn, $ITM_EMPLOYEE);
    $ITM_EMPLOYEE_row = mysqli_fetch_array($ITM_EMPLOYEE_result);

    $LOC_IDX = "SELECT * FROM ITM_LOCATION WHERE LOC_IDX={$row['LOC_IDX']}";
    $LOC_IDX_result = mysqli_query($dbconn, $LOC_IDX);
    $LOC_IDX_row = mysqli_fetch_array($LOC_IDX_result);

    $SUP_IDX = "SELECT * FROM ITM_SUPPLIER WHERE SUP_IDX={$row['SUP_IDX']}";
    $SUP_IDX_result = mysqli_query($dbconn, $SUP_IDX);
    $SUP_IDX_row = mysqli_fetch_array($SUP_IDX_result);

    $ITM_ASS_LOG = "SELECT *, 
					(
						SELECT MEM_NAME FROM ITM_MEMBER im 
						WHERE il.REG_IDX = im.MEM_IDX 
					) AS MEM_NAME 
	 				FROM ITM_ASS_LOG il
					WHERE il.ASS_IDX= '{$_GET['ASS_IDX']}' 
					ORDER BY il.AL_IDX DESC";
    $ITM_ASS_LOG_result = mysqli_query($dbconn, $ITM_ASS_LOG);

	$ITM_HARDWARE = "SELECT * FROM ITM_HARDWARE WHERE ASS_IDX = {$_GET['ASS_IDX']}";
	$ITM_HARDWARE_RESULT = mysqli_query($dbconn, $ITM_HARDWARE);
	$ITM_HARDWARE_ROW = mysqli_fetch_array($ITM_HARDWARE_RESULT);

	$ITM_HARDWARE_OS_ARR = explode('', $ITM_HARDWARE_ROW['OS']);

	$ITM_HARDWARE_CPU_ARR = explode('', $ITM_HARDWARE_ROW['CPU']);


	$ITM_HARDWARE_MEMORY_ARR = explode('', $ITM_HARDWARE_ROW['MEMORY']);
	$ITM_HARDWARE_MEMORY = "";


	$ITM_SOFTWARE = "SELECT * FROM ITM_SOFTWARE WHERE ASS_IDX = {$_GET['ASS_IDX']}";
	$ITM_SOFTWARE_RESULT = mysqli_query($dbconn, $ITM_SOFTWARE);

	if ($row['IMAGE'] == "") {
		$src = 'src="../_img/noimg.png" style="width:50px"';
	}else{
		$src = 'src="../upload/assetImg/'.$row['IMAGE'].' "alt="자산사진"';
	}
?>
 --%>

<%-- Removed legacy PHP page depth declaration --%>

<!doctype html>
<html lang="ko">
 <head>
   <%@ include file="../_inc/title.jsp" %>
 </head>
<body>
<%@ include file="../_inc/header.jsp" %>

	<div id="contents">
		<div class="tit_search">
			<h2>자산 관리</h2>
		</div>
		<!-- 글삭제 -->
<%-- 		<p class="delContent"><a onclick="window.open('<?='../popup/asset/contAssetDel.php?ass_idx='.$row['ASS_IDX']?>', '삭제팝업', 'width=500, height=300')" href="#none"><img src="../itman_static/_img/del_view.png"></a></p> --%>
		<p class="delContent"><a href="<c:url value='/popup/asset/contAssetDel.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'삭제팝업','width=500, height=300'); return false;"><img src="<c:url value='/itman_static/_img/del_view.png'/>" alt="삭제"></a></p>

		<div class="viewTop">
			<div class="img">
				<span><img id="img" src="<c:url value='/upload/asset/${assetVO.image }'/>" onerror = "this.src='../itman_static/_img/noimg.png'" alt="자산이미지 썸네일"/></span>
				<p class="filebox">
				  <label for="filename">파일찾기</label> 
				  <form id="FILE_FORM" method="post" enctype="multipart/form-data" action="">
					<input type="file" id="filename" class="upload-hidden" style="display:none">
				  </form>
				</p>
			</div>
			<ul class="adminView">
				<li>
					<p class="tit">일련번호(ULID)</p>
					<p class="cont">${assetVO.assUlid }</p>
				</li> 
				<li>
					<p class="tit">자산명</p>
					<p class="cont">${assetVO.assName }</p>
					<p class="edit"><a href="<c:url value='/popup/asset/assetNameInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
				</li> 
				<li>
					<p class="tit">분류</p>
					<p class="cont">${assetVO.assCatName }</p>
					<p class="edit"><a href="<c:url value='/popup/asset/assetCategoryInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
				</li> 
				<li>
					<p class="tit">최초 등록 일시</p>
					<p class="cont">${assetVO.regDate }</p>
				</li>
				<li>
					<p class="tit">상태</p>
					<p class="cont">${assetVO.staName }</p>
					<p class="edit"><a href="<c:url value='/popup/asset/assetStateInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
				</li> 
				<li>
					<p class="tit">위치</p>
					<p class="cont">${assetVO.locName }</p>
					<p class="edit"><a href="<c:url value='/popup/asset/assetLocationInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
				</li> 
				<li>
					<p class="tit">사용직원</p>
					<p class="cont">${assetVO.empName }</p>
					<p class="edit"><a href="<c:url value='/popup/asset/assetEmployeeInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
				</li>
				<li>
					<p class="tit">최종 수정 일시</p>
					<p class="cont">${assetVO.modDate }</p>
				</li> 
			</ul>
		</div>

		<h3>구매 정보</h3>
		<ul class="adminView v02">
			<li>
				<p class="tit">구매처</p>
				<p class="cont">${assetVO.supName }</p>
				<p class="edit"><a href="<c:url value='/popup/asset/assetSupplyInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
			</li> <br/>
			<li>
				<p class="tit">최초 구매일</p>
				<p class="cont">
				<c:choose>
					<c:when test="${!empty assetVO.buyDate }">
						${assetVO.buyDate }
					</c:when>
					<c:otherwise>
						-
					</c:otherwise>
				</c:choose>
				</p>
				<p class="edit"><a href="<c:url value='/popup/asset/assetBuyDateInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
			</li> <br/>
			<li>
				<p class="tit">가격(원)</p>
				<p class="cont">${assetVO.price }</p>
				<p class="edit"><a href="<c:url value='/popup/asset/assetPriceInfoEdit.do?assIdx=${assetVO.assIdx}'/>" onclick="window.open(this.href,'수정팝업','width=500, height=300'); return false;" class="edit">수정</a></p>
			</li> <br/>
		</ul>

		<h3>부속품 정보</h3>
		<div class="table_box">
			<table>
				<colgroup><col width="100px"><col width="auto"></colgroup>
				<tbody>
					<tr>
						<th>OS</th>
						<td>-</td>
					</tr>
					<tr>
						<th>CPU</th>
						<td>-</td>
					</tr>
					<tr>
						<th>MEMORY</th>
						<td>-</td>
					</tr>
				</tbody>
			</table>
		</div>

		<h3>소프트웨어 정보</h3>
		<div class="table_box">
			<table>
				<colgroup><col width="*"></colgroup>
				<thead>
					<tr>
						<th>Name</th>
						<th>Vendor</th>
						<th>Version</th>
					</tr>
				</thead>
				<tbody>
					<tr><td colspan="3">-</td></tr>
				</tbody>
			</table>
		</div>

		<h3>히스토리</h3>
		<div class="Basic">
			<ul class="adminList history">
				<li class="tit">
					<p class="admin">처리자</p>
					<p class="date">일시</p>
					<p class="tit">분류</p>
					<p class="stat02">활동 구분</p>
					<p class="change v02">내용</p>
					<p class="etc v02">비고</p>
				</li> 
				<c:forEach var="log" items="${assetLogList}">
					<li>
						<p class="admin">${log.egovItmanMemberVO.memName}</p>
						<p class="date">${log.regDate}</p>
						<p class="tit">${log.alCat}</p>
						<p class="stat02">${log.alType}</p>
						<p class="change v02">${log.alCont}</p>
						<p class="etc v02">${log.alNote}</p>
					</li>
				</c:forEach>
				<c:if test="${empty assetLogList}">
					<li class="nocont">히스토리가 없습니다.</li>
				</c:if>
			</ul>
		</div>
	</div>
	<%@ include file="../_inc/footer.jsp" %>
	<%-- Removed legacy JS that posted to PHP endpoints --%>
</body>
</html>