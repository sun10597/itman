package egovframework.itman.asset.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;

@Service("egovItmanAssetService")
public class EgovItmanAssetServiceImpl implements EgovItmanAssetService{
	
	@Resource(name="egovItmanAssetDAO")
	EgovItmanAssetDAO egovItmanAssetDAO;

	@Override
	public List<EgovItmanAssetVO> selectAssetList(EgovItmanAssetVO egovItmanAssetVO) {
		
		return egovItmanAssetDAO.selectAssetList(egovItmanAssetVO);
	}

	@Override
	public int selectAssetListTotCnt(EgovItmanAssetVO egovItmanAssetVO) {
		return egovItmanAssetDAO.selectAssetListTotCnt(egovItmanAssetVO);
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

	@Override
	public String selectNextUlid(Map<String, Object> params) {
		return egovItmanAssetDAO.selectNextUlid(params);
	}
	
	@Override
	public EgovItmanAssetVO selectAssetByUlid(String assUlid) {
		return egovItmanAssetDAO.selectAssetByUlid(assUlid);
	}
}

