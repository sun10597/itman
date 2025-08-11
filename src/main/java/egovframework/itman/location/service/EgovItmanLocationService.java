package egovframework.itman.location.service;

import java.util.List;

public interface EgovItmanLocationService {

	List<EgovItmanLocationVO> selectLocationList(EgovItmanLocationVO searchVO);

	int selectLocationListTotCnt(EgovItmanLocationVO searchVO);

	int insertLocation(EgovItmanLocationVO egovItmanLocationVO);

}