package egovframework.itman.asset.category.service;

import java.util.List;

import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanAssetCategoryService {

	List<EgovItmanAssetCategoryVO> selectAssetCategoryList(EgovItmanGroupVO egovItmanGroupVO);

	int insertAssetCategory(EgovItmanAssetCategoryVO egovItmanAssetCategoryVO);

}
