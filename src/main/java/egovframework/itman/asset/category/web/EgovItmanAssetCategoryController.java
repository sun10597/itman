package egovframework.itman.asset.category.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EgovItmanAssetCategoryController {

	@RequestMapping("/popup/contWriteAssetCategory.do")
	public String contWriteAssetCategory() {
		
		return "itman/popup/contWriteAssetCategory";
	}
}
