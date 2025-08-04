<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
         <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html lang="ko">
<head>
  <%@ include file="../_inc/title.jsp" %>
  <title>로그인</title>
</head>
<body>
  <div id="contents">
    <div class="user_box">
      <p class="tit">
        <a href="${pageContext.request.contextPath}/itman/index.do">
          <img src="${pageContext.request.contextPath}/itman_static/_img/itman_logo.png" alt="아이티맨"/>
        </a>
      </p>
      
      <form action="${pageContext.request.contextPath}/itman/user/loginProc.do"
            name="frm" id="frm" method="post">
        <ul class="mem">
          <li>
            <p>이메일</p>
            <div><input type="text" id="memMail" name="memMail"/></div>
          </li>
          <li>
            <p>비밀번호</p>
            <div><input type="password" id="memPw" name="memPw"/></div>
          </li>
        </ul>
        <p class="user_btn">
          <a href="javascript:frm.submit();">로그인</a>
        </p>
      </form>

      <p class="mam_btn">
        <a href="./join01.do">회원가입</a>
        <a href="./findEmail.do">이메일 찾기</a>
        <a href="./findPass.do">비밀번호 찾기</a>
      </p>
    </div>
  </div>

<%@ include file="../_inc/footer.jsp" %>

  <script>
    function fn_submit() {
      document.getElementById('frm').submit();
    }
    
    <c:if test="${not empty error}">
    alert("${error}");
    </c:if>
  </script>

</body>
</html>
