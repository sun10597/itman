package egovframework.itman.asset.service;

import java.util.List;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanAssetService {

	List<EgovItmanAssetVO> selectAssetList(EgovItmanGroupVO egovItmanGroupVO);

	int countAssetInGroup(EgovItmanGroupVO egovItmanGroupVO);

	int insertAsset(EgovItmanAssetVO egovItmanAssetVO);

	EgovItmanAssetVO selectAsset(String assIdx);
}
