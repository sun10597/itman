package egovframework.itman.division.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.division.service.EgovItmanDivisionService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;

@Service("egovItmanDivisionService")
public class EgovItmanDivisionServiceImpl implements EgovItmanDivisionService{

	@Resource(name = "egovItmanDivisionDAO")
	EgovItmanDivisionDAO egovItmanDivisionDAO;
	
	@Override
	public String selectDivision(EgovItmanEmployeeVO egovItmanEmployeeVO) {
		return egovItmanDivisionDAO.selectDivision(egovItmanEmployeeVO);
	}

}
