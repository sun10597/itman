<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!doctype html>
<html lang="ko">
 <head>
 <%@ include file="../_inc/title.jsp" %>
 </head>
<body>

	<div id="popup">
		<div class="pop_tit">
			<p class="title">자산 분류 추가 팝업</p>
		</div>
		<div class="pop_cont">
            <form method="post" id="assetCateForm" action="./ppProcess/writeAssetCategoryProc.do?groIdx=${groIdx }">
			<ul class="contEdit">
				<li>
					<p class="tit">분류이름 <span>*</span></p>
					<p class="cont"><input type="text" id="assCatName" name="assCatName" value=""></p>
				</li>
				<li>
					<p class="tit">코드번호 <span>*</span></p>
					<p class="cont"><input type="text" id="assCatCode" name="assCatCode" value="" placeholder="자산 일련번호에 사용될 코드 번호 입니다."></p>
				</li>
				<li>
					<p class="tit">비고</p>
					<p class="cont"><input name="slNote" type="text" /></p>
				</li>
			</ul>
			<p class="pop_btn"><a href="javascript:window.close();" class="del">취소</a><a href="javascript:formSubmit();" class="comp">작성</a></p>
			</form>
		</div>
	</div>
<script>

    function formSubmit(){
			$ass_cat_name_empty = $("#assCatName").val().trim();
			$ass_cat_code_empty = $("#assCatCode").val().trim();

			if(!$ass_cat_name_empty || !$ass_cat_code_empty){
				alert("필수 값을 입력해주세요!");
			}else{
				$("#assetCateForm").submit();
			}
		}

</script>
</body>
</html>
