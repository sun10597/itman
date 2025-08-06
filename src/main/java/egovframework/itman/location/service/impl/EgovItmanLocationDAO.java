package egovframework.itman.location.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationVO;

@Repository("egovItmanLocationDAO")
public class EgovItmanLocationDAO extends EgovAbstractMapper{

	public List<EgovItmanLocationVO> selectLocationList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanLocationDAO.selectLocationList", egovItmanGroupVO);
	}

	public int insertLocation(EgovItmanLocationVO egovItmanLocationVO) {
		return insert("egovItmanLocationDAO.insertLocation", egovItmanLocationVO);
	}

	
}
