package egovframework.itman.position.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanPositionController {

	@RequestMapping("html/ingroup/spotList.do")
	public String spotList(@RequestParam("groIdx") String groIdx, Model model) {
		
//		groIdx -> service -> model
		return "itman/html/ingroup/spotList";
	}
}
