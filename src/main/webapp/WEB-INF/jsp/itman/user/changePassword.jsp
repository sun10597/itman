<%@ page language="java" pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="ko">
<head>
<%@include file="../_inc/title.jsp" %>
</head>

<body>
	<div id="contents">
		<div class="user_box join">
			<p class="tit"><a href="${pageContext.request.contextPath}/index.do">
          		<img src="${pageContext.request.contextPath}/itman_static/_img/itman_logo.png" alt="아이티맨"/>
        		</a></p>
			<p class="find_tit">
				재설정할<br/>
				비밀번호를<br/>
				입력해주세요.
			</p>
			<form action="changePassProc.do" name="frm" id="frm" method="post">
			<ul class="mem">
				<li>
					<p>비밀번호</p>
					<div><input type="password" id="memPw" name="memPw"></div>
				</li>
				<li>
					<p>비밀번호 확인</p>
					<div>
						<input type="password" id="memPwCh" name="memPwCh">
					</div>
				</li>
			</ul>

            <input type="hidden" name="memName" value="${memName}">
            <input type="hidden" name="memMail" value="${memMail}">
            <input type="hidden" name="memTel" value="${memTel}">
            <input type="hidden" name="memIdx" value="${sessionScope.memIdx}">

			<p class="user_btn"><a href="javascript:fn_submit();">비밀번호 변경</a></p>
			</form>
		</div>
	</div>
	<%@ include file="/WEB-INF/jsp/itman/_inc/footer.jsp" %>
</body>
<script language="javascript">
function fn_submit(){
	// userpw값이 비어있으면 실행.
	if($("#memPw").val().trim() == ""){
	alert("비밀번호를 입력해주세요.");
	$("#memPw").focus();
	return false;
	}
    // userpw_ch값이 비어있으면 실행.
	if($("#memPwCh").val().trim() == ""){
		alert("비밀번호를 입력해주세요.");
		$("#memPwCh").focus();
		return false;
	}
    // userpw값이 6자 이상 20자 이하를 벗어나면 실행.
	if($("#memPw").val().trim().length < 6 || $("#memPw").val().trim().length > 20){
		alert("비밀번호는 6자 이상 20자 이하로 입력해주세요.");
		$("#memPw").focus();
		return false;
	}
	// userpw값과 userpw_ch값이 다르면 실행.
    if($("#memPw").val().trim() != $("#memPwCh").val().trim()) {
        alert('비밀번호가 다릅니다. 다시 입력해주세요.');
        $("#memPw").focus();
        return false;
    }
    document.frm.submit();  // 또는 $("#frm").submit();

}
</script>

<c:if test="${not empty msg}">
    <script>
        alert("${msg}");
    </script>
</c:if>

</html>
