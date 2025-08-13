package egovframework.itman.Estate.service;

import java.util.List;

public interface EgovItmanEstateService {
    List<EgovItmanEstateVO> selectStateList(EgovItmanEstateSearchVO searchVO) throws Exception;
    int selectStateListTotCnt(EgovItmanEstateSearchVO searchVO) throws Exception;
    EgovItmanEstateVO selectStateDetail(String stIdx) throws Exception;
    void insertState(EgovItmanEstateVO stateVO) throws Exception;
    void updateState(EgovItmanEstateVO stateVO) throws Exception;
    void deleteState(EgovItmanEstateVO stateVO) throws Exception;
}