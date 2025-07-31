package egovframework.itman.dashboard.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanDashboardController {

	@RequestMapping("html/ingroup/dashboard.do")
	public String dashboard(@RequestParam("groIdx") String groIdx, Model model) {
		
		// groIdx -> service -> model
		return "itman/html/ingroup/dashboard";
	}
}
