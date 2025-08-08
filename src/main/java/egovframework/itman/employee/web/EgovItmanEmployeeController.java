package egovframework.itman.employee.web;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.employee.service.EgovItmanEmployeeDivisionVO;
import egovframework.itman.employee.service.EgovItmanEmployeePositionVO;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeStateVO;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.employee.service.EgovItmnaEmployeeSearchVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanEmployeeController {
	
	@Resource(name = "egovItmanEmployeeService")
	EgovItmanEmployeeService egovItmanEmployeeService;
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
    // ========================================
    // 직원 목록 조회 (페이징)
    // ========================================
    @RequestMapping("/ingroup/emploList.do")
    public String selectEmploList(
    		@ModelAttribute("searchVO") EgovItmnaEmployeeSearchVO searchVO, 
    		EgovItmanGroupVO egovItmanGroupVO,
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model
    		) throws Exception {

    	String groIdx = (String) session.getAttribute("groIdx");
    	String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		egovItmanGroupVO.setGroIdx(groIdx);
		String groupImage = egovItmanGroupService.selectGroupImage(egovItmanGroupVO);
		model.addAttribute("groupImage", groupImage);
    	
		searchVO.setGroIdx(groIdx);
    	
        PaginationInfo paginationInfo = new PaginationInfo();
        paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
        paginationInfo.setPageSize(searchVO.getPageSize());

        searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
        searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<?> resultList = egovItmanEmployeeService.selectEmploList(searchVO);
        int totCnt = egovItmanEmployeeService.selectEmploListTotCnt(searchVO);
        paginationInfo.setTotalRecordCount(totCnt);

        model.addAttribute("resultList", resultList);
        model.addAttribute("paginationInfo", paginationInfo);

        return "itman/ingroup/emploList";
    }


    // ========================================
    // 직원 등록 폼 이동
    // ========================================
    @RequestMapping("/ingroup/emploWrite.do")
    public String emploWriteForm(@RequestParam("groIdx") String groIdx, Model model) throws Exception {

        // TODO: 실제 서비스 호출하여 리스트 받아오기
        List<?> divisionList = new java.util.ArrayList<>();
        List<?> positionList = new java.util.ArrayList<>();
        List<?> stateList = new java.util.ArrayList<>();

        model.addAttribute("divisionList", divisionList);
        model.addAttribute("positionList", positionList);
        model.addAttribute("stateList", stateList);
        model.addAttribute("groIdx", groIdx);

        return "itman/ingroup/emploWrite";
    }

    // ========================================
    // 부서 등록 팝업 폼 열기 (GET)
    // ========================================
    @RequestMapping(value = "/popup/emploDivisionWrite.do", method = RequestMethod.GET)
    public String divisionWriteForm(@RequestParam(value = "groIdx", required = false) String groIdx, Model model) {

        model.addAttribute("divisionVO", new EgovItmanEmployeeDivisionVO());
        model.addAttribute("groIdx", groIdx);

        return "itman/popup/employee/emploDivisionWrite";  // JSP 위치
    }

    // ========================================
    // 부서 등록 저장 처리 (POST, 팝업용)
    // ========================================
    @RequestMapping(value = "/popup/employee/emploDivisionWriteProc.do", method = RequestMethod.POST)
    public String divisionWriteProc(@ModelAttribute("divisionVO") EgovItmanEmployeeDivisionVO divisionVO,
                                    Model model,
                                    HttpSession session) throws Exception {

        // 세션에서 그룹 및 등록자 정보 받아 VO에 세팅
        String group = (String) session.getAttribute("group");
        String regIdx = (String) session.getAttribute("userIDX");
        if(group == null) group = "";  
        if(regIdx == null) regIdx = ""; 
        divisionVO.setGroIdx(group);
        divisionVO.setRegIdx(regIdx);
        divisionVO.setDelYn("N");
        divisionVO.setRegDate(new Date());
         
        // 저장 처리 호출
        egovItmanEmployeeService.insertDivision(divisionVO);

    

        model.addAttribute("msg", "상태가 성공적으로 생성되었습니다!");

        return "itman/common/msgAlertReload";  // 스크립트만 출력하는 JSP
    }
 // ========================================
 // 직위 등록 팝업 폼 열기 (GET)
 // ========================================
 // EgovItmanEmployeeController.java

    @RequestMapping(value = "/popup/emploPositionWrite.do", method = RequestMethod.GET)
    public String positionWriteForm(@RequestParam("groIdx") String groIdx, Model model) {
        
        // 1. JSP가 사용할 수 있도록 "positionVO"라는 이름으로 빈 객체를 생성합니다.
        EgovItmanEmployeePositionVO positionVO = new EgovItmanEmployeePositionVO();
        
        // 2. hidden 필드에 값을 넣기 위해 groIdx 값을 미리 설정해줍니다.
        positionVO.setGroIdx(groIdx);
        
        // 3. "positionVO"라는 이름으로 모델에 담아 JSP로 전달합니다.
        model.addAttribute("positionVO", positionVO);
        
        // 4. JSP 파일을 엽니다.
        return "itman/popup/employee/emploPositionWrite";
    }
 // ========================================
 // 직위 등록 저장 처리 (POST, 팝업용)
 // ========================================
 @RequestMapping(value = "/popup/employee/emploPositionWriteProc.do", method = RequestMethod.POST)
 public String positionWriteProc(@ModelAttribute("positionVO") EgovItmanEmployeePositionVO positionVO,
                                 Model model,
                                 HttpSession session) throws Exception {
     String group = (String) session.getAttribute("group");
     String regIdx = (String) session.getAttribute("userIDX");

     positionVO.setGroIdx(group);
     positionVO.setRegIdx(regIdx);
     positionVO.setDelYn("N");
     positionVO.setRegDate(new Date());

     egovItmanEmployeeService.insertPosition(positionVO); // 아래 4단계에서 만들 서비스 메서드

     model.addAttribute("msg", "직위가 성공적으로 생성되었습니다!");
     return "itman/common/msgAlertReload";
 }
//EgovItmanEmployeeController.java 파일 안에 추가

//... (기존 코드) ...

//========================================
//상태 등록 팝업 폼 열기 (GET)
//========================================
@RequestMapping(value = "/popup/emploStateWrite.do", method = RequestMethod.GET)
public String stateWriteForm(@RequestParam("groIdx") String groIdx, Model model) {
  EgovItmanEmployeeStateVO stateVO = new EgovItmanEmployeeStateVO();
  stateVO.setGroIdx(groIdx);
  model.addAttribute("stateVO", stateVO);
  return "itman/popup/employee/emploStateWrite";
}

//========================================
//상태 등록 저장 처리 (POST, 팝업용)
//========================================
@RequestMapping(value = "/popup/employee/emploStateWriteProc.do", method = RequestMethod.POST)
public String stateWriteProc(@ModelAttribute("stateVO") EgovItmanEmployeeStateVO stateVO,
                           Model model,
                           HttpSession session) throws Exception {
  String regIdx = (String) session.getAttribute("memIdx"); // 세션 키 확인 필요
  stateVO.setRegIdx(regIdx);
  
  egovItmanEmployeeService.insertState(stateVO); // 아래 4단계에서 만들 서비스 메서드

  model.addAttribute("msg", "상태가 성공적으로 생성되었습니다!");
  return "itman/common/msgAlertReload";
}
    


    // --- 여기서부터 필요하면 추가 기능 구현 ---
	@RequestMapping("popup/searchPop.do")
	public String searchPop(
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		EgovItmanGroupVO egovItmanGroupVO = new EgovItmanGroupVO();
		egovItmanGroupVO.setGroIdx(groIdx);
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeService.selectEmployeeList(egovItmanGroupVO);
		model.addAttribute("employeeList", employeeList);
		
		return "itman/popup/searchPop";
	}
	
	@RequestMapping("ingroup/eStatList.do")
	public String eStatList(
			EgovItmanGroupVO egovItmanGroupVO,
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		egovItmanGroupVO.setGroIdx(groIdx);
		String groupImage = egovItmanGroupService.selectGroupImage(egovItmanGroupVO);
		model.addAttribute("groupImage", groupImage);
		
		return "itman/ingroup/eStatList";
	}
}
