package egovframework.itman.asset.category.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanAssetCategoryService")
public class EgovItmanAssetCategoryServiceImpl implements EgovItmanAssetCategoryService{

	@Resource(name = "egovItmanAssetCategoryDAO")
	EgovItmanAssetCategoryDAO egovItmanAssetCategoryDAO;

	@Override
	public List<EgovItmanAssetVO> selectAssetCategoryList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanAssetCategoryDAO.selectAssetCategoryList(egovItmanGroupVO);
	}
	
	
}
