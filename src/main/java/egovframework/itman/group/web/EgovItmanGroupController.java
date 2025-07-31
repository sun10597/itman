package egovframework.itman.group.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EgovItmanGroupController {

	@RequestMapping("/html/group.do")
	public String group(
	        @RequestParam(value="searchType", required=false) String searchType,
	        @RequestParam(value="keyword", required=false) String keyword,
	        @RequestParam(value="page", required=false, defaultValue="1") int page,
	        Model model) throws Exception {

	    // ... (페이징 정보 설정 로직) ...

	    // 1. 서비스 호출해서 목록과 전체 개수 가져오기
	    List<EmployeeVO> employeeList = employeeService.selectEmployeeList(searchVO);
	    int totalCount = employeeService.selectEmployeeListTotCnt(searchVO);
	    paginationInfo.setTotalRecordCount(totalCount);

	    // 2. Model에 데이터 담기 (이 부분이 JSP로 데이터를 전달)
	    model.addAttribute("employeeList", employeeList); // ★ 직원 목록
	    model.addAttribute("paginationInfo", paginationInfo); // ★ 페이징 정보
	    model.addAttribute("totalCount", totalCount); // ★ 전체 개수
	    model.addAttribute("searchVO", searchVO); // ★ 검색 조건 유지

	    // 3. JSP 파일 경로 반환
	    return "itman/group";
	}
}
