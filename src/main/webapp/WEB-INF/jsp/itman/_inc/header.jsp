<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<?php
    include("dbconn.php");
	include "/home/itman/public_html/html/_inc/loginTest.php";
    $group = $_SESSION['group'];
    // $smn_sql = "SELECT * FROM ITM_GROUP WHERE GRO_OWNER_IDX = '".$_SESSION['userIDX']."'";
	$smn_sql = "SELECT * FROM ITM_GROUP WHERE REG_IDX = '{$_SESSION['userIDX']}' AND DEL_YN = 'N'";
    $smn_result = mysqli_query($dbconn, $smn_sql);
	// $_SESSION['group'] = $_GET['group'];
	
	$GROUP_IMG_SQL = "SELECT GRO_IMG FROM ITM_GROUP WHERE GRO_IDX={$_SESSION['group']}";
	$GROUP_IMG_QUERY = mysqli_query($dbconn, $GROUP_IMG_SQL);
	$GROUP_IMG_RESULT = mysqli_fetch_array($GROUP_IMG_QUERY);
	

	$GROUP_IMG = $GROUP_IMG_RESULT['GRO_IMG'];

	if($GROUP_IMG == ""){
		$GROUP_IMG = "no_img.png";
	}

	$ITM_ASSET = "SELECT * FROM ITM_ASSET WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_ASSET_result = mysqli_query($dbconn, $ITM_ASSET);
	$ITM_ASSET_COUNT = mysqli_num_rows($ITM_ASSET_result);
	
    $ITM_EMPLOYEE = "SELECT * FROM ITM_EMPLOYE WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_EMPLOYEE_result = mysqli_query($dbconn, $ITM_EMPLOYEE);
	$ITM_EMPLOYEE_COUNT = mysqli_num_rows($ITM_EMPLOYEE_result);
	
    $ITM_DIVISION = "SELECT * FROM ITM_DIVISION WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_DIVISION_result = mysqli_query($dbconn, $ITM_DIVISION);
	$ITM_DIVISION_COUNT = mysqli_num_rows($ITM_DIVISION_result);
	
    $ITM_POSITION = "SELECT * FROM ITM_POSITION WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_POSITION_result = mysqli_query($dbconn, $ITM_POSITION);
	$ITM_POSITION_COUNT = mysqli_num_rows($ITM_POSITION_result);
	
    $ITM_SUPPLIER = "SELECT * FROM ITM_SUPPLIER WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_SUPPLIER_result = mysqli_query($dbconn, $ITM_SUPPLIER);
	$ITM_SUPPLIER_COUNT = mysqli_num_rows($ITM_SUPPLIER_result);
	
    $ITM_LOCATION = "SELECT * FROM ITM_LOCATION WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_LOCATION_result = mysqli_query($dbconn, $ITM_LOCATION);
	$ITM_LOCATION_COUNT = mysqli_num_rows($ITM_LOCATION_result);
	
    $ITM_STATE = "SELECT * FROM ITM_STATE WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_STATE_result = mysqli_query($dbconn, $ITM_STATE);
	$ITM_STATE_COUNT = mysqli_num_rows($ITM_STATE_result);
	
    $ITM_EMP_STATE = "SELECT * FROM ITM_EMP_STATE WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_EMP_STATE_result = mysqli_query($dbconn, $ITM_EMP_STATE);
	$ITM_EMP_STATE_COUNT = mysqli_num_rows($ITM_EMP_STATE_result);

    $ITM_ASSET_CATEGORY = "SELECT * FROM ITM_ASSET_CATEGORY WHERE GRO_IDX={$_SESSION['group']} AND DEL_YN='N'";
    $ITM_ASSET_CATEGORY_result = mysqli_query($dbconn, $ITM_ASSET_CATEGORY);
	$ITM_ASSET_CATEGORY_COUNT = mysqli_num_rows($ITM_ASSET_CATEGORY_result);
	
?>

<header>
	<div class="h_left">
	<p class="ham"><a href="#none"><span></span><span></span><span></span></a></p>
		<!-- <h1><a href="dashboard.php"><img src="https://www.withsystem.com/with2019/_img/comn/logo2020.png" alt="위드시스템" /></a></h1> -->
		<h1><a href="dashboard.do"><img src="<?="/itman_static/groupImage/".$GROUP_IMG?>" alt="" /></a></h1>
		<div class="tmn">
			<p class="m_tit"></p>
			<ul class="list">
    <%-- 
        컨트롤러에서 Model 객체에 현재 페이지 번호(page_num_depth_01)와
        각 메뉴의 카운트(itmAssetCount 등)를 담아서 전달해야 합니다.
        model.addAttribute("page_num_depth_01", "2");
        model.addAttribute("itmEmployeeCount", 10);
     --%>
    <li class="${page_num_depth_01 == '0' ? 'on' : ''}">
        <a href="<c:url value='/dashboard.do'/>">대시보드</a>
    </li>
    <li class="${page_num_depth_01 == '1' ? 'on' : ''}">
        <a href="<c:url value='/assetslist.do'/>">자산 관리 <span>${itmAssetCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '2' ? 'on' : ''}">
        <a href="<c:url value='/emplolist.do'/>">직원 관리 <span>${itmEmployeeCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '3' ? 'on' : ''}">
        <a href="<c:url value='/departlist.do'/>">부서 관리 <span>${itmDivisionCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '4' ? 'on' : ''}">
        <a href="<c:url value='/spotlist.do'/>">직위 관리 <span>${itmPositionCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '5' ? 'on' : ''}">
        <a href="<c:url value='/buylist.do'/>">구매처 관리 <span>${itmSupplierCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '6' ? 'on' : ''}">
        <a href="<c:url value='/loclist.do'/>">위치 관리 <span>${itmLocationCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '11' ? 'on' : ''}">
        <a href="<c:url value='/assetCategory.do'/>">자산 분류 관리 <span>${itmAssetCategoryCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '7' ? 'on' : ''}">
        <a href="<c:url value='/dStatlist.do'/>">자산 상태 관리 <span>${itmStateCount}</span></a>
    </li>
    <li class="${page_num_depth_01 == '8' ? 'on' : ''}">
        <a href="<c:url value='/eStatlist.do'/>">직원 상태 관리 <span>${itmEmpStateCount}</span></a>
    </li>
    <li></li>
</ul>
		</div>
	</div>
	<div class="h_right">
		<a href="#" class="hr_btn"><span></span><span></span><span></span></a>
		<p class="hr_box">
			<span><?= $_SESSION['username']; ?>님</span>
			<a href="/html/user/mypage.do" class="mypage">마이페이지</a>
			<a href="/html/user/logout_proc.do" class="logout">로그아웃</a>
			<a href="/html/group.do" class="group">전체그룹메인</a>
		</p>
	</div>
</header>

<!-- 사이드메뉴 -->
<div class="smn">
	<ul class="smn_list">
		<li>
			<?php
				while(($smn_row = mysqli_fetch_array($smn_result))) {
			?>
				<li>
					<p><a href="#"><?= $smn_row['GRO_NAME']; ?></a></p>
					<ul>
                        <!-- post로 group_proc에 값보내기 -->
						<!-- <li><a href="javascript:movePage(<?= $smn_row['GRO_IDX']; ?>,0);">대시보드</a></li> -->
                        <li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=0">대시보드</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=1">자산 관리</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=2">직원 관리</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=3">부서 관리</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=4">직위 관리</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=5">구매처 관리</a></li>
						<li><a href="/html/group_proc.do?group=<?= $smn_row['GRO_IDX']; ?>&id=6">위치 관리</a></li>
					</ul>
				</li>
			<?php } ?>
		<li>

	</ul>
	<p class="go_itman"><a href="<c:url value='/html.do'/>"><span><img src="<c:url value='/itman_static/_img/_favicon/apple-icon-180x180.png'/>"></span>아이티맨 메인으로가기</a></p>
</div>

<script>
    function movePage($groupIDX, $pageIDX){
		<?php echo "location.href='/html/group_proc.php?group=$groupIDX&id=$pageIDX'"; ?>
	};
</script>


<!-- 비고팝업 -->
<div class="more_layer">
	<div class="bg"></div>
	<div class="pop-layer">
		<div class="pop_tit">
			<p class="title">비고</p>
			<p class="close"><a class="cbtn" href="#none"><img src="/html/_img/close.png" alt="닫기" /></a></p>
		</div>
		<div class="pop_cont">
		</div>
	</div>
</div>
<!-- 비고팝업 끝 -->
