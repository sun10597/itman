package egovframework.itman.employee.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EgovItmanEmployeeController {

	@RequestMapping("/html/ingroup/emploList.do")
	public String emploList() {
		
		return "itman/html/ingroup/emploList";
	}
}
