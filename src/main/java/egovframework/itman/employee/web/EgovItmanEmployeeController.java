package egovframework.itman.employee.web;

import java.util.List;
import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmnaEmployeeSearchVO;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo; // <- 이건 프레임워크가 제공하는 '도구'

// 우리가 직접 만드는 '결과물'
@Controller
public class EgovItmanEmployeeController {

    @Resource(name = "egovItmanEmployeeService")
    private EgovItmanEmployeeService egovItmanEmployeeService;

    @RequestMapping("/ingroup/emploList.do")
    public String selectEmploList(@ModelAttribute("searchVO") EgovItmnaEmployeeSearchVO searchVO, Model model) throws Exception {
    	
        PaginationInfo paginationInfo = new PaginationInfo();
        paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
        paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
        paginationInfo.setPageSize(searchVO.getPageSize());

        searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
        searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
        searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

        List<?> resultList = egovItmanEmployeeService.selectEmploList(searchVO);
        int totCnt = egovItmanEmployeeService.selectEmploListTotCnt(searchVO);
        paginationInfo.setTotalRecordCount(totCnt);

        model.addAttribute("resultList", resultList);
        model.addAttribute("paginationInfo", paginationInfo);

        return "itman/ingroup/emploList";
    }
}