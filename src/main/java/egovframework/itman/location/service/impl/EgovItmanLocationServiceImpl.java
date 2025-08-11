package egovframework.itman.location.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

// import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationService;
import egovframework.itman.location.service.EgovItmanLocationVO;

@Service("egovItmanLocationService")
public class EgovItmanLocationServiceImpl extends EgovAbstractServiceImpl implements EgovItmanLocationService{

	@Resource(name = "egovItmanLocationDAO")
	EgovItmanLocationDAO egovItmanLocationDAO;

	@Override
	public List<EgovItmanLocationVO> selectLocationList(EgovItmanLocationVO searchVO) {
		return egovItmanLocationDAO.selectLocationList(searchVO);
	}

	@Override
	public int selectLocationListTotCnt(EgovItmanLocationVO searchVO) {
		return egovItmanLocationDAO.selectLocationListTotCnt(searchVO);
	}

	@Override
	public int insertLocation(EgovItmanLocationVO egovItmanLocationVO) {
		return egovItmanLocationDAO.insertLocation(egovItmanLocationVO);
	}
	
}
