package egovframework.itman.asset.category.service.impl;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanAssetCategoryDAO")
public class EgovItmanAssetCategoryDAO extends EgovAbstractMapper{

	public List<EgovItmanAssetCategoryVO> selectAssetCategoryList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanAssetCategoryDAO.selectAssetCategoryList", egovItmanGroupVO);
	}

	public int insertAssetCategory(EgovItmanAssetCategoryVO egovItmanAssetCategoryVO) {
		return insert("egovItmanAssetCategoryDAO.insertAssetCategory", egovItmanAssetCategoryVO);
	}
	
	public String selectAssetCategoryCode(Map<String, Object> params) {
		return selectOne("egovItmanAssetCategoryDAO.selectAssetCategoryCode", params);
	}
	
}
