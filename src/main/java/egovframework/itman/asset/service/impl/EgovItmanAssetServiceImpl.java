package egovframework.itman.asset.service.impl;

import java.util.List;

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
		
		List<EgovItmanAssetVO> assetList = egovItmanAssetDAO.selectAssetList(egovItmanGroupVO);
		
		for (EgovItmanAssetVO assetVO: assetList) {
			System.err.println("assetVO.getAssName(): " + assetVO.getAssName());
			System.err.println("assetVO.getAssCatName(): " + assetVO.getAssCatName());
			System.err.println("assetVO.getAssCatName(): " + assetVO.getAssCatName());
			System.err.println("assetVO.getAssCatName(): " + assetVO.getAssCatName());
			System.err.println("assetVO.getAssCatName(): " + assetVO.getAssCatName());
		}
		
		return assetList;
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
}
