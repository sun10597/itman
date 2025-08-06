package egovframework.itman.employee.web;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Controller
public class EgovItmanEmployeeController {
	
	@Resource(name = "egovItmanEmployeeService")
	EgovItmanEmployeeService egovItmanEmployeeService;

	@RequestMapping("ingroup/emploList.do")
	public String emploList(@RequestParam("groIdx") String groIdx, Model model) {
		
		// groIdx -> service -> model
		return "itman/ingroup/emploList";
	}
	
	@RequestMapping("popup/searchPop.do")
	public String searchPop(
			@RequestParam("groIdx") String groIdx,
			Model model
			) {
		
		EgovItmanGroupVO egovItmanGroupVO = new EgovItmanGroupVO();
		egovItmanGroupVO.setGroIdx(groIdx);
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeService.selectEmployeeList(egovItmanGroupVO);
		model.addAttribute("employeeList", employeeList);
		
		return "itman/popup/searchPop";
	}
}
