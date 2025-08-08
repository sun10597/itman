package egovframework.itman.dashboard.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.dashboard.service.EgovItmanDashboardService;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Controller
public class EgovItmanDashboardController {
	
	@Resource(name = "egovItmanDashboardService")
	EgovItmanDashboardService egovItmanDashboardService;
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
	@RequestMapping("ingroup/dashboard.do")
	public String dashboard(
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
		
		egovItmanGroupVO.setGroIdx(groIdx);
		List<EgovItmanStateVO> assetStateList = egovItmanDashboardService.selectAssetStateList(egovItmanGroupVO);
		List<EgovItmanAssetLogVO> egovItmanAssetLogList = egovItmanDashboardService.selectAssetLogList(egovItmanGroupVO);
		model.addAttribute("assetStateList", assetStateList);
		model.addAttribute("egovItmanAssetLogList", egovItmanAssetLogList);
		
		
		
		return "itman/ingroup/dashboard";
	}
}
