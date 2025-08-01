package egovframework.itman.supplier.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanSupplierController {

	@RequestMapping("html/ingroup/buyList.do")
	public String buyList(@RequestParam("groIdx") String groIdx, Model model) {
		
//		groIdx -> service -> model
		return "itman/html/ingroup/buyList";
	}
}
