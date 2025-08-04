package egovframework.itman.location.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanLocationController {

	@RequestMapping("html/ingroup/locList.do")
	public String locList(@RequestParam("groIdx") String groIdx, Model model) {
		
//		groIdx -> service -> model
		return "itman/html/ingroup/locList";
	}
}
