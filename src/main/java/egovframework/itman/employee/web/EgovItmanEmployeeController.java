package egovframework.itman.employee.web;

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
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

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
    // 직원 목록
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
 // EgovItmanEmployeeController.java
    @RequestMapping("/ingroup/emploWrite.do")
    public String emploWriteForm(@RequestParam("groIdx") String groIdx, Model model) throws Exception {
        List<?> divisionList = egovItmanEmployeeService.selectDivisionList(groIdx);
        List<?> positionList = egovItmanEmployeeService.selectPositionList(groIdx);
        List<?> stateList = egovItmanEmployeeService.selectStateList(groIdx);

        // EgovItmanEmployeeVO 객체를 생성하고 groIdx를 설정합니다.
        EgovItmanEmployeeVO emploVO = new EgovItmanEmployeeVO();
        emploVO.setGroIdx(groIdx);

        // emploVO 객체를 모델에 추가합니다.
        model.addAttribute("divisionList", divisionList);
        model.addAttribute("positionList", positionList);
        model.addAttribute("stateList", stateList);
        model.addAttribute("emploVO", emploVO); 
        
        return "itman/ingroup/emploWrite";
    }
 // EgovItmanEmployeeController.java
 // ========================================
 // 직원 등록 저장 처리 (POST)
 // ========================================
 @RequestMapping(value = "/ingroup/emploWriteProc.do", method = RequestMethod.POST)
 public String emploWriteProc(@ModelAttribute("emploVO") EgovItmanEmployeeVO emploVO,
                              Model model,
                              HttpSession session) throws Exception {
     String regIdx = (String) session.getAttribute("memIdx"); 

     // 세션에 값이 없을 경우 임시로 "tester" 값을 사용
     if (regIdx == null) {
         regIdx = "tester"; 
     }
     
     emploVO.setRegIdx(regIdx);

     // TODO: 직원 정보를 DB에 저장하는 Service 메소드를 호출해야 합니다.
     egovItmanEmployeeService.insertEmplo(emploVO); 

     // 등록 후 목록 페이지로 리다이렉트
     return "redirect:/ingroup/emploList.do?groIdx=" + emploVO.getGroIdx();
 }
    // ========================================
    // 부서 등록 (팝업)
    // ========================================
    @RequestMapping(value = "/popup/emploDivisionWrite.do", method = RequestMethod.GET)
    public String divisionWriteForm(@RequestParam("groIdx") String groIdx, Model model) {
        EgovItmanEmployeeDivisionVO divisionVO = new EgovItmanEmployeeDivisionVO();
        divisionVO.setGroIdx(groIdx);
        model.addAttribute("divisionVO", divisionVO);
        return "itman/popup/employee/emploDivisionWrite";
    }

 // EgovItmanEmployeeController.java

 // EgovItmanEmployeeController.java
    @RequestMapping(value = "/popup/employee/emploDivisionWriteProc.do", method = RequestMethod.POST)
    public String divisionWriteProc(@ModelAttribute("divisionVO") EgovItmanEmployeeDivisionVO divisionVO,
                                    Model model,
                                    HttpSession session) throws Exception {
        String regIdx = (String) session.getAttribute("memIdx");

        // 세션에 값이 없을 경우 임시로 "tester" 값을 사용
        if (regIdx == null) {
            regIdx = "tester";
        }

        divisionVO.setRegIdx(regIdx);
        egovItmanEmployeeService.insertDivision(divisionVO);

        model.addAttribute("msg", "부서가 성공적으로 생성되었습니다!");
        return "itman/common/msgAlertReload";
    }
 // EgovItmanEmployeeController.java 파일 안에 추가

 // ========================================
 // 직위 등록 팝업 폼 열기 (GET)
 // ========================================
 @RequestMapping(value = "/popup/emploPositionWrite.do", method = RequestMethod.GET)
 public String positionWriteForm(@RequestParam("groIdx") String groIdx, Model model) {
     EgovItmanEmployeePositionVO positionVO = new EgovItmanEmployeePositionVO();
     positionVO.setGroIdx(groIdx);
     model.addAttribute("positionVO", positionVO);
     return "itman/popup/employee/emploPositionWrite";
 }

 // ========================================
 // 직위 등록 저장 처리 (POST)
 // ========================================
 @RequestMapping(value = "/popup/employee/emploPositionWriteProc.do", method = RequestMethod.POST)
 public String positionWriteProc(@ModelAttribute("positionVO") EgovItmanEmployeePositionVO positionVO,
                                 Model model,
                                 HttpSession session) throws Exception {
     String regIdx = (String) session.getAttribute("memIdx"); // 실제 사용하는 세션 키로 확인 필요
     positionVO.setRegIdx(regIdx);

     egovItmanEmployeeService.insertPosition(positionVO);
     
     model.addAttribute("msg", "직위가 성공적으로 생성되었습니다!");
     return "itman/common/msgAlertReload";
 }
    // ========================================
    // 상태 등록 (팝업)
    // ========================================
    @RequestMapping(value = "/popup/emploStateWrite.do", method = RequestMethod.GET)
    public String stateWriteForm(@RequestParam("groIdx") String groIdx, Model model) {
        EgovItmanEmployeeStateVO stateVO = new EgovItmanEmployeeStateVO();
        stateVO.setGroIdx(groIdx);
        model.addAttribute("stateVO", stateVO);
        return "itman/popup/employee/emploStateWrite";
    }

    @RequestMapping(value = "/popup/employee/emploStateWriteProc.do", method = RequestMethod.POST)
    public String stateWriteProc(@ModelAttribute("stateVO") EgovItmanEmployeeStateVO stateVO,
                                 Model model,
                                 HttpSession session) throws Exception {
        String regIdx = (String) session.getAttribute("memIdx"); // 실제 사용하는 세션 키로 확인 필요
        stateVO.setRegIdx(regIdx);
      
        // Service를 호출하여 DB에 저장합니다. (Service 및 하위 기능 구현 필요)
        egovItmanEmployeeService.insertState(stateVO);
      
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
