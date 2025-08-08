package egovframework.itman.asset.service;

import java.util.List;
import java.util.Map;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanAssetService {

	List<EgovItmanAssetVO> selectAssetList(EgovItmanGroupVO egovItmanGroupVO);

	int countAssetInGroup(EgovItmanGroupVO egovItmanGroupVO);

	int insertAsset(EgovItmanAssetVO egovItmanAssetVO);

	EgovItmanAssetVO selectAsset(String assIdx);

	int deleteAsset(Map<String, Object> params);
}
