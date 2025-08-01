package egovframework.itman.division.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanDivisionController {

	@RequestMapping("html/ingroup/departList.do")
	public String departList(@RequestParam("groIdx") String groIdx, Model model) {
		
//		groIdx -> service -> model
		return "itman/html/ingroup/departList";
	}
}
