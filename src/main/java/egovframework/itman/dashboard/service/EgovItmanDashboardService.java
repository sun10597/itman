package egovframework.itman.dashboard.service;

import java.util.List;

import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateVO;

public interface EgovItmanDashboardService {

	List<EgovItmanStateVO> selectAssetStateList(EgovItmanGroupVO egovItmanGroupVO);

	List<EgovItmanAssetLogVO> selectAssetLogList(EgovItmanGroupVO egovItmanGroupVO);


	
}
