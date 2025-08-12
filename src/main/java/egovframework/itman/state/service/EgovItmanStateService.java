package egovframework.itman.state.service;

import java.util.List;

public interface EgovItmanStateService {
    List<EgovItmanStateVO> selectStateList(EgovItmanStateSearchVO searchVO) throws Exception;
    int selectStateListTotCnt(EgovItmanStateSearchVO searchVO) throws Exception;
    EgovItmanStateVO selectStateDetail(String stIdx) throws Exception;
    void insertState(EgovItmanStateVO stateVO) throws Exception;
    void updateState(EgovItmanStateVO stateVO) throws Exception;
    void deleteState(EgovItmanStateVO stateVO) throws Exception;
}