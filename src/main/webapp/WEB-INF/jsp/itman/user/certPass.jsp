<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html lang="ko">
 <head>
<%@ include file="/WEB-INF/jsp/itman/_inc/title.jsp" %>
 </head>
<body>
	<div id="contents">
    <div class="user_box join">
        <p class="tit">
            <a href="${pageContext.request.contextPath}/index.do">
          		<img src="${pageContext.request.contextPath}/itman_static/_img/itman_logo.png" alt="아이티맨"/>
        	</a>
        </p>
        <p class="find_tit">
            이메일로<br/>
            전송된 인증 번호를<br/>
            입력해주세요.
        </p>
        
        <c:set var="nextPage" value="${pageContext.request.contextPath}/user/joinProc.do" />
    	<c:if test="${mode eq '비밀번호찾기'}">
        	<c:set var="nextPage" value="${pageContext.request.contextPath}/user/compPass.do" />
    	</c:if>
    
    
        <form action="${nextPage}" method="post" id="frm" onsubmit="return fn_submit();">
            <ul class="mem">
                <li>
                    <div><input type="text" id="verCode" name="verCode" placeholder="인증번호를 입력해 주세요."></div>
                </li>
            </ul>

         	<input type="hidden" name="memName" value="${userVO.memName}">
      		<input type="hidden" name="memMail" value="${userVO.memMail}">
      		<input type="hidden" name="memPw" value="${userVO.memPw}">
      		<input type="hidden" name="memTel" value="${userVO.memTel}">
      		<input type="hidden" name="mode" value="${mode}">

		    <input type="hidden" id="ecNum" name="ecNum" value="${procVO.ecNum}">
      		<input type="hidden" id="regDate" name="regDate" value="${procVO.regDate}">

            <p class="user_btn"><a href="javascript:fn_submit();">다음</a></p>

        </form>
    </div>
</div>
<%@ include file="/WEB-INF/jsp/itman/_inc/footer.jsp" %>

<script>
function fn_submit(){
    const now = new Date();
    const regTime = new Date(document.getElementById("regDate").value);
    const inputCode = document.getElementById("verCode").value.trim();
    const randCode = document.getElementById("ecNum").value.trim();
    console.log("입력값:", inputCode);
    console.log("랜덤코드:", randCode);
    console.log("비교 결과:", inputCode === randCode);

    if (now - regTime > 1000 * 60 * 5) {  // 예: 5분 초과
        alert("인증시간이 초과했습니다. 다시 입력해주세요.");
        return false;
    }

    if (inputCode === "") {
        alert("인증번호를 입력해주세요.");
        document.getElementById("verCode").focus();
        return false;
    }

    if (inputCode !== randCode) {
        alert("인증번호를 다시 확인해주세요.");
        document.getElementById("verCode").focus();
        return false;
    }

    document.getElementById("frm").submit();
}
</script>

	<c:if test="${not empty error }">
    	<script>
    		alert("${error}");
    	</script>
    </c:if>

</body>
</html>