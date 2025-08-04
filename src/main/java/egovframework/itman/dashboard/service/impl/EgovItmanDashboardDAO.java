package egovframework.itman.dashboard.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Repository("egovItmanDashboardDAO")
public class EgovItmanDashboardDAO extends EgovAbstractMapper{

	public List<EgovItmanStateVO> selectAssetStateList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanDashboardDAO.selectAssetStateList", egovItmanGroupVO);
	}

	public List<EgovItmanAssetLogVO> selectAssetLogList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanDashboardDAO.selectAssetLogList", egovItmanGroupVO);
	}

}
