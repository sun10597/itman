package egovframework.itman.asset.category.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanAssetCategoryService")
public class EgovItmanAssetCategoryServiceImpl implements EgovItmanAssetCategoryService{

	@Resource(name = "egovItmanAssetCategoryDAO")
	EgovItmanAssetCategoryDAO egovItmanAssetCategoryDAO;

	@Override
	public List<EgovItmanAssetCategoryVO> selectAssetCategoryList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanAssetCategoryDAO.selectAssetCategoryList(egovItmanGroupVO);
	}

	@Override
	public int insertAssetCategory(EgovItmanAssetCategoryVO egovItmanAssetCategoryVO) {
		return egovItmanAssetCategoryDAO.insertAssetCategory(egovItmanAssetCategoryVO);
	}
	
	@Override
	public String selectAssetCategoryCode(Map<String, Object> params) {
		return egovItmanAssetCategoryDAO.selectAssetCategoryCode(params);
	}
	
	
}
