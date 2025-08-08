package egovframework.itman.division.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanDivisionController {
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;

	@RequestMapping("ingroup/departList.do")
	public String departList(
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
		
//		groIdx -> service -> model
		return "itman/ingroup/departList";
	}
}
