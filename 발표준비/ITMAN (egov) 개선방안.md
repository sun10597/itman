1. url 변경
    - 현재: php의 폴더 구조를 따르는 형식에 의존
    - 개선: 기능별 이름 부여

2. 팝업 메시지 관리
    - msgAlertLogin.jsp, msgAlertReload.jsp 이외에도 분산되어있는 redirect 메시지와 일관적이지 않은 오류 메시지 관리

3. `href="javascript:fn_submit();"`
    - javaScript로 분리

4. 유효성 검사 강화
    - form 제출 시 유효성 검사 강화
        >ex) 현재 assetWrite시 Controller에서 비어있는 값에 대한 처리가 없음.

5. 패키지 개선
    - 현재: 서비스 객체 단위별 패키지 구조
    - 개선: 페이지 단위 또는 기타 다른 방식으로 구조 개선 필요

6. 부속품 정보와 소프트웨어 정보 갱신 구현