package egovframework.itman.location.service;

import java.util.List;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanLocationService {

	List<EgovItmanLocationVO> selectLocationList(EgovItmanGroupVO egovItmanGroupVO);

	int insertLocation(EgovItmanLocationVO egovItmanLocationVO);

}
