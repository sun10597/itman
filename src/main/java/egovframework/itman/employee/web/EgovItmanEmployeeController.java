package egovframework.itman.employee.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanEmployeeController {

	@RequestMapping("html/ingroup/emploList.do")
	public String emploList(@RequestParam("groIdx") String groIdx, Model model) {
		
		// groIdx -> service -> model
		return "itman/html/ingroup/emploList";
	}
}
