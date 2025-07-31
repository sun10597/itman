package egovframework.itman.group.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EgovItmanGroupController {

	@RequestMapping("/html/group.do")
	public String group() {
		
		return "itman/group";
	}
}
