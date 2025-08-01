package egovframework.itman.employee.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanEmployeeDAO")
public class EgovItmanEmployeeDAO extends EgovAbstractMapper {

	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanEmployeeDAO.selectEmployeeList", egovItmanGroupVO);
	}
}
