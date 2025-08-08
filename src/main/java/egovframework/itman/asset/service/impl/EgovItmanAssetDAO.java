package egovframework.itman.asset.service.impl;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanAssetDAO")
public class EgovItmanAssetDAO extends EgovAbstractMapper{

	public List<EgovItmanAssetVO> selectAssetList (EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanAssetDAO.selectAssetList", egovItmanGroupVO);
	}

	public int insertAsset(EgovItmanAssetVO egovItmanAssetVO) {
		return insert("egovItmanAssetDAO.insertAsset", egovItmanAssetVO);
	}

	public EgovItmanAssetVO selectAsset(String assIdx) {
		return selectOne("egovItmanAssetDAO.selectAsset", assIdx);
	}

	public int deleteAsset(Map<String, Object> params) {
		return update("egovItmanAssetDAO.deleteAsset", params);
	}
}
