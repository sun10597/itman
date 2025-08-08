package egovframework.itman.asset.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanAssetService")
public class EgovItmanAssetServiceImpl implements EgovItmanAssetService{
	
	@Resource(name="egovItmanAssetDAO")
	EgovItmanAssetDAO egovItmanAssetDAO;

	@Override
	public List<EgovItmanAssetVO> selectAssetList(EgovItmanGroupVO egovItmanGroupVO) {
		
		return egovItmanAssetDAO.selectAssetList(egovItmanGroupVO);
	}

	@Override
	public int countAssetInGroup(EgovItmanGroupVO egovItmanGroupVO) {
		List<EgovItmanAssetVO> assetList = egovItmanAssetDAO.selectAssetList(egovItmanGroupVO);
		return assetList.size();
	}

	@Override
	public int insertAsset(EgovItmanAssetVO egovItmanAssetVO) {
		return egovItmanAssetDAO.insertAsset(egovItmanAssetVO);
	}

	@Override
	public EgovItmanAssetVO selectAsset(String assIdx) {
		return egovItmanAssetDAO.selectAsset(assIdx);
	}

	@Override
	public int deleteAsset(Map<String, Object> params) {
		return egovItmanAssetDAO.deleteAsset(params);
	}
}
