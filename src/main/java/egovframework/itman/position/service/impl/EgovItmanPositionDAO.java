package egovframework.itman.position.service.impl;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.employee.service.EgovItmanEmployeeVO;

@Repository("egovItmanPositionDAO")
public class EgovItmanPositionDAO extends EgovAbstractMapper{

	public String selectPosition(EgovItmanEmployeeVO egovItmanEmployeeVO) {
		return selectOne("egovItmanPositionDAO.selectPosition", egovItmanEmployeeVO);
	}

}
