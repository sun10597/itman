package egovframework.itman.division.service.impl;

import java.util.Map;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.employee.service.EgovItmanEmployeeVO;

@Repository("egovItmanDivisionDAO")
public class EgovItmanDivisionDAO extends EgovAbstractMapper{

	public String selectDivision(EgovItmanEmployeeVO egovItmanEmployeeVO) {
		return selectOne("egovItmanDivisionDAO.selectDivision", egovItmanEmployeeVO);
	}

	public String selectDivisionCode(Map<String, Object> params) {
		return selectOne("egovItmanDivisionDAO.selectDivisionCode", params);
	}

}
