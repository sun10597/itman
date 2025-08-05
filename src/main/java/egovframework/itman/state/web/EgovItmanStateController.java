package egovframework.itman.state.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import egovframework.itman.state.service.EgovItmanStateService;
import egovframework.itman.state.service.EgovItmanStateVO;

@Controller
public class EgovItmanStateController {
	
	@Resource(name = "egovItmanStateService")
	EgovItmanStateService egovItmanStateService;

	@RequestMapping("/popup/contWriteItmState.do")
	public String contWriteItmState(
			@RequestParam("groIdx") String groIdx,
			Model model
			) {
		
		model.addAttribute("groIdx", groIdx);
		
		return "itman/popup/contWriteItmState";
	}
	
	@RequestMapping("/popup/ppProcess/writeItmStateProc.do")
	public String writeItmStateProc(
			EgovItmanStateVO egovItmanStateVO,
			RedirectAttributes redirectAttribute,
			HttpSession session,
			@RequestParam("groIdx") String groIdx
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanStateVO.setRegIdx(memIdx);
		egovItmanStateVO.setGroIdx(groIdx);
		
		int result = egovItmanStateService.insertState(egovItmanStateVO);
		
		if (result == 1) {
			redirectAttribute.addFlashAttribute("msg", "추가되었습니다.");
		} else if (result == 0){
			redirectAttribute.addFlashAttribute("msg", "취소되었습니다.");
		}
		
		return "itman/common/close";
	}
}
