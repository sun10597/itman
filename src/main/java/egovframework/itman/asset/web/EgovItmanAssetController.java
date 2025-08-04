package egovframework.itman.asset.web;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Controller
public class EgovItmanAssetController {

	@Resource(name = "egovItmanAssetService")
	EgovItmanAssetService egovItmanAssetService;
	
	@RequestMapping("html/ingroup/assetsList.do")
	public String assetsList(EgovItmanGroupVO egovItmanGroupVO, Model model) {
		
		List<EgovItmanAssetVO> assetList = egovItmanAssetService.selectAssetList(egovItmanGroupVO);
		
		model.addAttribute("assetList", assetList);
		
		return "itman/html/ingroup/assetsList";
	}
}
