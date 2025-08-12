package egovframework.itman.division.service;

import java.util.Map;

import egovframework.itman.employee.service.EgovItmanEmployeeVO;

public interface EgovItmanDivisionService {

	String selectDivision(EgovItmanEmployeeVO egovItmanEmployeeVO);

	String selectDivisionCode(Map<String, Object> params);

}
