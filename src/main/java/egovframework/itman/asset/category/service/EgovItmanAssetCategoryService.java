package egovframework.itman.asset.category.service;

import java.util.List;
import java.util.Map;

import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanAssetCategoryService {

	List<EgovItmanAssetCategoryVO> selectAssetCategoryList(EgovItmanGroupVO egovItmanGroupVO);

	int insertAssetCategory(EgovItmanAssetCategoryVO egovItmanAssetCategoryVO);

	String selectAssetCategoryCode(Map<String, Object> params);

}
