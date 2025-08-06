package egovframework.itman.employee.service;

public class SearchVO {

    /** 검색 타입 (컨트롤러의 setSearchType과 일치) */
    private String searchType = "";
    
    /** 검색 키워드 */
    private String searchKeyword = "";
    
    /** 현재 페이지 번호 */
    private int pageIndex = 1;
    
    /** 페이지 당 게시물 수 (DB 쿼리용) */
    private int recordCountPerPage = 10;
    
    /** 페이지 목록에 보여줄 페이지 개수 (UI용) */
    private int pageSize = 10;
    
    /** DB 쿼리에서 사용할 시작 인덱스 */
    private int firstIndex = 0;
    
    // --- 이하 모든 변수에 대한 Getter & Setter ---

    public String getSearchType() {
        return searchType;
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }
    
    // 기존 searchCondition 관련 메서드는 유지하되, 내부적으로 searchType을 사용하도록 변경
    // 이렇게 하면 다른 곳에서 혹시 사용하더라도 문제가 발생하지 않습니다.
    public String getSearchCondition() {
        return this.searchType;
    }

    public void setSearchCondition(String searchCondition) {
        this.searchType = searchCondition;
    }

    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
    }

    public int getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(int pageIndex) {
        this.pageIndex = pageIndex;
    }

    public int getRecordCountPerPage() {
        return recordCountPerPage;
    }

    public void setRecordCountPerPage(int recordCountPerPage) {
        this.recordCountPerPage = recordCountPerPage;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getFirstIndex() {
        return (getPageIndex() - 1) * getRecordCountPerPage();
    }

    public void setFirstIndex(int firstIndex) {
        this.firstIndex = firstIndex;
    }
    
    public int getPageUnit() {
        return getRecordCountPerPage();
    }
    
    public void setPageUnit(int pageUnit) {
        this.recordCountPerPage = pageUnit;
    }
}