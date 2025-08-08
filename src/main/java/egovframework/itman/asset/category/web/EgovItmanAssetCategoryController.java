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

@Controller
public class EgovItmanAssetCategoryController {
	
	@Resource(name = "egovItmanAssetCategoryService")
	EgovItmanAssetCategoryService egovItmanAssetCategoryService;

	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;

	@RequestMapping("ingroup/assetCategory.do")
	public String locList(EgovItmanGroupVO egovItmanGroupVO,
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
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		egovItmanGroupVO.setGroIdx(groIdx);
		String groupImage = egovItmanGroupService.selectGroupImage(egovItmanGroupVO);
		model.addAttribute("groupImage", groupImage);
		
		return "itman/ingroup/aStatList";
	}
	
	@RequestMapping("ingroup/aHistory.do")
	public String aHistory(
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
		
		return "itman/ingroup/aHistory";
	}
	
}
