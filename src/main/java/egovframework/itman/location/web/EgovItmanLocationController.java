package egovframework.itman.location.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationService;
import egovframework.itman.location.service.EgovItmanLocationVO;

@Controller
public class EgovItmanLocationController {
	
	@Resource(name = "egovItmanLocationService")
	EgovItmanLocationService egovItmanLocationService;

	@RequestMapping("ingroup/locList.do")
	public String locList(@RequestParam("groIdx") String groIdx, Model model) {
		
		return "itman/ingroup/locList";
	}
	
	@RequestMapping("/popup/contWriteItmLocation.do")
	public String contWriteItmLocation(
			@RequestParam("groIdx") String groIdx,
			Model model
			) {
		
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
			EgovItmanGroupVO egovItmanGroupVO,
			Model model
			) {
		
		List<EgovItmanLocationVO> locationList = egovItmanLocationService.selectLocationList(egovItmanGroupVO);
		model.addAttribute("locationList", locationList);
		
		return "itman/popup/locationPop";
	}
	
}
