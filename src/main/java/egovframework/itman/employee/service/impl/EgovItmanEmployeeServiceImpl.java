package egovframework.itman.employee.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanEmployeeService")
public class EgovItmanEmployeeServiceImpl implements EgovItmanEmployeeService{

	@Resource(name="egovItmanEmployeeDAO")
	EgovItmanEmployeeDAO egovItmanEmployeeDAO;
	
	@Override
	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);
	}

	@Override
	public int countEmployeeInGroup(EgovItmanGroupVO egovItmanGroupVO) {
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);
		return employeeList.size();
	}

}
