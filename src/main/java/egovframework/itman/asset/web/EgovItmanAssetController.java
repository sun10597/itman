package egovframework.itman.asset.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanAssetController {

	@Resource(name = "egovItmanAssetService")
	EgovItmanAssetService egovItmanAssetService;
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
	@RequestMapping("ingroup/assetsList.do")
	public String assetsList(
			EgovItmanGroupVO egovItmanGroupVO, 
			@RequestParam("groIdx") String groIdx,
			HttpSession session,
			Model model) {
		
		List<EgovItmanAssetVO> assetList = egovItmanAssetService.selectAssetList(egovItmanGroupVO);
		model.addAttribute("assetList", assetList);
		
		egovItmanGroupVO.setGroOwnerIdx(groIdx);
		String groupImage = egovItmanGroupService.selectGroupImage(egovItmanGroupVO);
		model.addAttribute("groupImage", groupImage);
		
		String memIdx = (String) session.getAttribute("memIdx");
		EgovItmanMemberVO egovItmanMemberVO = new EgovItmanMemberVO();
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		model.addAttribute("groIdx", groIdx);
		
		
		
		return "itman/ingroup/assetsList";
	}
}
