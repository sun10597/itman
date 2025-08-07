package egovframework.itman.position.service.impl;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.position.service.EgovItmanPositionService;

@Service("egovItmanPositionService")
public class EgovItmanPositionServiceImpl implements EgovItmanPositionService{

	@Resource(name = "egovItmanPositionDAO")
	EgovItmanPositionDAO egovItmanPositionDAO;
	
	@Override
	public String selectPosition(EgovItmanEmployeeVO egovItmanEmployeeVO) {
		return egovItmanPositionDAO.selectPosition(egovItmanEmployeeVO);
	}
}
