package egovframework.itman.asset.category.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;
import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;
import egovframework.itman.state.service.EgovItmanStateVO;
import egovframework.itman.asset.log.service.EgovItmanAssetLogService;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

@Controller
public class EgovItmanAssetCategoryController {
	
	@Resource(name = "egovItmanAssetCategoryService")
	EgovItmanAssetCategoryService egovItmanAssetCategoryService;

	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;

	@Resource(name = "egovItmanAssetLogService")
	EgovItmanAssetLogService egovItmanAssetLogService;

	@RequestMapping("ingroup/assetCategory.do")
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
		
		return "itman/ingroup/assetCategory";
	}
	
	@RequestMapping("/popup/contWriteAssetCategory.do")
	public String contWriteAssetCategory(
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		model.addAttribute("groIdx", groIdx);
		
		return "itman/popup/contWriteAssetCategory";
	}
	
	@RequestMapping("/popup/ppProcess/writeAssetCategoryProc.do")
	public String writeAssetCategoryProc(
			@RequestParam("groIdx") String groIdx,
			EgovItmanAssetCategoryVO egovItmanAssetCategoryVO,
			Model model,
			HttpSession session
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanAssetCategoryVO.setRegIdx(memIdx);
		egovItmanAssetCategoryVO.setGroIdx(groIdx);
		int result = egovItmanAssetCategoryService.insertAssetCategory(egovItmanAssetCategoryVO);
		
		if (result == 1) {
			model.addAttribute("msg", "추가되었습니다.");
		} else if (result == 0){
			model.addAttribute("msg", "취소되었습니다.");
		}
		
		return "itman/common/msgAlertReload";
	}
	
	@RequestMapping("ingroup/aStatList.do")
	public String aStatList(
			EgovItmanGroupVO egovItmanGroupVO,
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
		
		return "itman/ingroup/aStatList";
	}
	
	@RequestMapping("ingroup/aHistory.do")
	public String aHistory(
			EgovItmanGroupVO egovItmanGroupVO,
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model,
			EgovItmanAssetLogVO egovItmanAssetLogVO
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		EgovItmanAssetLogVO searchVO = egovItmanAssetLogVO;
		searchVO.setGroIdx(groIdx);
		
		/** 상단 공통 그룹 정보 */
		egovItmanGroupVO.setGroIdx(groIdx);
		EgovItmanGroupVO groupVO = egovItmanGroupService.selectGroup(egovItmanGroupVO);
		model.addAttribute("groupVO", groupVO);
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		// 페이징 설정 (유효성 검사 포함)
		PaginationInfo paginationInfo = new PaginationInfo();
		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getRecordCountPerPage());
		paginationInfo.setPageSize(searchVO.getPageSize());
		
		// 총 건수 먼저 조회하여 총 페이지 수 산출
		int totCnt = egovItmanAssetLogService.selectAssetLogListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		int totalPageCount = paginationInfo.getTotalPageCount();
		
		// 페이지 번호 유효성 검사 및 보정
		int currentPageNo = searchVO.getPageIndex();
		if (currentPageNo < 1) {
			currentPageNo = 1;
		}
		if (totalPageCount > 0 && currentPageNo > totalPageCount) {
			currentPageNo = totalPageCount;
		}
		paginationInfo.setCurrentPageNo(currentPageNo);
		searchVO.setPageIndex(currentPageNo);
		
		// 목록 조회를 위한 OFFSET/LIMIT 재설정
		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
		
		// 데이터 조회
		List<EgovItmanAssetLogVO> assetLogList = egovItmanAssetLogService.selectAssetLogList(searchVO);
		
		model.addAttribute("assetLogList", assetLogList);
		model.addAttribute("paginationInfo", paginationInfo);
		model.addAttribute("egovItmanAssetLogVO", searchVO);
		
		return "itman/ingroup/aHistory";
	}
}
