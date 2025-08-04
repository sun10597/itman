package egovframework.itman.dashboard.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.dashboard.service.EgovItmanDashboardService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Service("egovItmanDashboardService")
public class EgovItmanDashboardServiceImpl implements EgovItmanDashboardService{

	@Resource(name="egovItmanDashboardDAO")
	EgovItmanDashboardDAO egovItmanDashboardDAO;
	
	@Override
	public List<EgovItmanStateVO> selectAssetStateList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanDashboardDAO.selectAssetStateList(egovItmanGroupVO);
	}

	@Override
	public List<EgovItmanAssetLogVO> selectAssetLogList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanDashboardDAO.selectAssetLogList(egovItmanGroupVO);
	}


}
