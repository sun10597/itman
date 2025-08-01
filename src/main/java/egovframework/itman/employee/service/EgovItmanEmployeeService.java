package egovframework.itman.employee.service;

import java.util.List;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanEmployeeService {

	List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO);

	int countEmployeeInGroup(EgovItmanGroupVO egovItmanGroupVO);

}
