
package egovframework.itman.employee.service;



public class EgovItmanGroupVO {

    // (기존 직원 정보 변수들은 그대로 둡니다)
    private int empIdx;
    private String empNum;
    // ...

    // -- 검색 및 페이징 처리를 위해 아래 변수들을 추가 --

    /** 검색조건 */
    private String searchCondition = "";
    
    /** 검색키워드 */
    private String searchKeyword = "";
    
    /** 현재페이지 */
    private int pageIndex = 1;
    
    /** 페이지갯수 */
    private int pageUnit = 10;
    
    /** 페이지사이즈 */
    private int pageSize = 10;
    
    /** firstIndex */
    private int firstIndex = 1;
    
    /** recordCountPerPage */
    private int recordCountPerPage = 10;
    
    public String getSearchCondition() {
        return searchCondition;
    }
    public void setSearchCondition(String searchCondition) {
        this.searchCondition = searchCondition;
    }
   
}