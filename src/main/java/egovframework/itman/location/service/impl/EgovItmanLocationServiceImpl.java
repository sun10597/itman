package egovframework.itman.location.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationService;
import egovframework.itman.location.service.EgovItmanLocationVO;

@Service("egovItmanLocationService")
public class EgovItmanLocationServiceImpl implements EgovItmanLocationService{

	@Resource(name = "egovItmanLocationDAO")
	EgovItmanLocationDAO egovItmanLocationDAO;

	@Override
	public List<EgovItmanLocationVO> selectLocationList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanLocationDAO.selectLocationList(egovItmanGroupVO);
	}

	@Override
	public int insertLocation(EgovItmanLocationVO egovItmanLocationVO) {
		return egovItmanLocationDAO.insertLocation(egovItmanLocationVO);
	}
	
}
