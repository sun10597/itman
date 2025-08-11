package egovframework.itman.location.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationService;
import egovframework.itman.location.service.EgovItmanLocationVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanLocationController {
	
	@Resource(name = "egovItmanLocationService")
	EgovItmanLocationService egovItmanLocationService;
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;

	@RequestMapping("ingroup/locList.do")
	public String locList(EgovItmanGroupVO egovItmanGroupVO,
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		egovItmanGroupVO.setGroIdx(groIdx);
		EgovItmanGroupVO groupVO = egovItmanGroupService.selectGroup(egovItmanGroupVO);
		model.addAttribute("groupVO", groupVO);
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		return "itman/ingroup/locList";
	}
	
	@RequestMapping("/popup/contWriteItmLocation.do")
	public String contWriteItmLocation(
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		model.addAttribute("groIdx", groIdx);
		
		return "itman/popup/contWriteItmLocation";
	}
	
	@RequestMapping("/popup/ppProcess/writeItmLocationProc.do")
	public String writeItmLocationProc(
			EgovItmanLocationVO egovItmanLocationVO,
			Model model,
			HttpSession session,
			@RequestParam("groIdx") String groIdx
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanLocationVO.setRegIdx(memIdx);
		egovItmanLocationVO.setGroIdx(groIdx);
		
		int result = egovItmanLocationService.insertLocation(egovItmanLocationVO);
		
		if (result == 1) {
			model.addAttribute("msg", "추가되었습니다.");
		} else if (result == 0){
			model.addAttribute("msg", "취소되었습니다.");
		}
		
		return "itman/common/msgAlertReload";
	}
	
		@RequestMapping("/popup/locationPop.do")
	public String locationPop(
			EgovItmanLocationVO searchVO,
			Model model,
			HttpSession session,
			@RequestParam(value="searchKeyword", required=false) String searchKeyword
			) throws Exception {
		
		/** paging setting */
		PaginationInfo paginationInfo = new PaginationInfo();
		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
		paginationInfo.setPageSize(searchVO.getPageSize());

		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		String groIdx = (String) session.getAttribute("groIdx");
		searchVO.setGroIdx(groIdx);
		searchVO.setLocName(searchKeyword);

		List<EgovItmanLocationVO> locationList = egovItmanLocationService.selectLocationList(searchVO);
		model.addAttribute("locationList", locationList);

		int totCnt = egovItmanLocationService.selectLocationListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);
		
		return "itman/popup/locationPop";
	}
	
}
