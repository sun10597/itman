package egovframework.itman.supplier.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationVO;
import egovframework.itman.supplier.service.EgovItmanSupplierService;
import egovframework.itman.supplier.service.EgovItmanSupplierVO;

@Controller
public class EgovItmanSupplierController {
	
	@Resource(name = "egovItmanSupplierService")
	EgovItmanSupplierService egovItmanSupplierService;
	
	//조회
	@RequestMapping("ingroup/buyList.do")
	public String buyList(@RequestParam("groIdx") String groIdx, Model model) {
		
//		groIdx -> service -> model
		return "itman/ingroup/buyList";
	}
	
	//추가
	@RequestMapping("popup/contWriteItmSupplier.do")
	public String contWiteItmSupplier(
			@RequestParam("groIdx") String groIdx,
			Model model
			) {
		
		model.addAttribute("groIdx", groIdx);
		
		return "itman/popup/contWriteItmSupplier";
	}
	//추가Proc
	@RequestMapping("popup/ppProcess/writeItmSupplierProc.do")
	public String writeItmSupplierProc(
			EgovItmanSupplierVO egovItmanSupplierVO,
			Model model,
			HttpSession session,
			@RequestParam("groIdx") String groIdx
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanSupplierVO.setRegIdx(memIdx);
		egovItmanSupplierVO.setGroIdx(groIdx);
		
		int result = egovItmanSupplierService.insertSupplier(egovItmanSupplierVO);
		
		if (result == 1) {
			model.addAttribute("msg", "추가되었습니다.");
		} else if (result == 0){
			model.addAttribute("msg", "취소되었습니다.");
		}
		
		return "itman/common/msgAlertReload";
	}
	
	@RequestMapping("popup/supplierPop.do")
	public String supplierPop(
			EgovItmanGroupVO egovItmanGroupVO,
			Model model
			) {
		
		List<EgovItmanSupplierVO> supplierList = egovItmanSupplierService.selectSupplierList(egovItmanGroupVO);
		model.addAttribute("supplierList", supplierList);
		
		return "itman/popup/supplierPop";
	}
}
