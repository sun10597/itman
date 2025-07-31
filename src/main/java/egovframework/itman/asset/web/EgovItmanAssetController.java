package egovframework.itman.asset.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EgovItmanAssetController {

	@RequestMapping("html/ingroup/assetsList.do")
	public String assetsList(@RequestParam("groIdx") String groIdx, Model model) {
		
		// groIdx -> service -> model
		return "itman/html/ingroup/assetsList";
	}
}
