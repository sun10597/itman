package egovframework.itman.dashboard.web;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.dashboard.service.EgovItmanDashboardService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Controller
public class EgovItmanDashboardController {
	
	@Resource(name = "egovItmanDashboardService")
	EgovItmanDashboardService egovItmanDashboardService;
	
	@RequestMapping("html/ingroup/dashboard.do")
	public String dashboard(EgovItmanGroupVO egovItmanGroupVO, Model model) {
		
		if (egovItmanGroupVO == null) {
			egovItmanGroupVO.setGroIdx("987");
		}
		
		List<EgovItmanStateVO> assetStateList = egovItmanDashboardService.selectAssetStateList(egovItmanGroupVO);
		List<EgovItmanAssetLogVO> egovItmanAssetLogList = egovItmanDashboardService.selectAssetLogList(egovItmanGroupVO);
		
		model.addAttribute("assetStateList", assetStateList);
		model.addAttribute("egovItmanAssetLogList", egovItmanAssetLogList);
		
		
		return "itman/html/ingroup/dashboard";
	}
}
