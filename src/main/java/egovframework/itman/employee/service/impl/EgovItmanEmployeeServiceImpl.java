package egovframework.itman.employee.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.division.service.EgovItmanDivisionService;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.position.service.EgovItmanPositionService;

@Service("egovItmanEmployeeService")
public class EgovItmanEmployeeServiceImpl implements EgovItmanEmployeeService {

	@Resource(name = "egovItmanEmployeeDAO")
	EgovItmanEmployeeDAO egovItmanEmployeeDAO;

	@Resource(name = "egovItmanDivisionService")
	EgovItmanDivisionService egovItmanDivisionService;

	@Resource(name = "egovItmanPositionService")
	EgovItmanPositionService egovItmanPositionService;

	@Override
	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);
		
		for (EgovItmanEmployeeVO egovItmanEmployeeVO: employeeList) {
			
			String divName = egovItmanDivisionService.selectDivision(egovItmanEmployeeVO);
			String posName = egovItmanPositionService.selectPosition(egovItmanEmployeeVO);
			
			egovItmanEmployeeVO.setDivName(divName);
			egovItmanEmployeeVO.setPosName(posName);
		}
		
		return employeeList;
	}

	@Override
	public int countEmployeeInGroup(EgovItmanGroupVO egovItmanGroupVO) {
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);

		return employeeList.size();
	}

}
