package egovframework.itman.state.service;

import java.util.List;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanStateService {

	List<EgovItmanStateVO> selectStateList(EgovItmanGroupVO egovItmanGroupVO);

	int insertState(EgovItmanStateVO egovItmanStateVO);

}
