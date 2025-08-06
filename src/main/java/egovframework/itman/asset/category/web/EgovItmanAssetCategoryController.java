package egovframework.itman.asset.category.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;

@Controller
public class EgovItmanAssetCategoryController {
	
	@Resource(name = "egovItmanAssetCategoryService")
	EgovItmanAssetCategoryService egovItmanAssetCategoryService;

	@RequestMapping("/popup/contWriteAssetCategory.do")
	public String contWriteAssetCategory(
			@RequestParam("groIdx") String groIdx,
			Model model
			) {
		
		model.addAttribute("groIdx", groIdx);
		
		return "itman/popup/contWriteAssetCategory";
	}
	
	@RequestMapping("/popup/ppProcess/writeAssetCategoryProc.do")
	public String writeAssetCategoryProc(
			@RequestParam("groIdx") String groIdx,
			EgovItmanAssetCategoryVO egovItmanAssetCategoryVO,
			Model model,
			HttpSession session
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanAssetCategoryVO.setRegIdx(memIdx);
		egovItmanAssetCategoryVO.setGroIdx(groIdx);
		int result = egovItmanAssetCategoryService.insertAssetCategory(egovItmanAssetCategoryVO);
		
		if (result == 1) {
			model.addAttribute("msg", "추가되었습니다.");
		} else if (result == 0){
			model.addAttribute("msg", "취소되었습니다.");
		}
		
		return "itman/common/msgAlertReload";
	}
}
