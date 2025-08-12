package egovframework.itman.state.service.impl;

import java.util.List;
import javax.annotation.Resource;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.egovframe.rte.fdl.cmmn.exception.EgovBizException;
import org.springframework.stereotype.Service;
import egovframework.itman.state.service.EgovItmanStateSearchVO;
import egovframework.itman.state.service.EgovItmanStateService;
import egovframework.itman.state.service.EgovItmanStateVO;

@Service("egovItmanStateService")
public class EgovItmanStateServiceImpl extends EgovAbstractServiceImpl implements EgovItmanStateService {
    
    @Resource(name = "egovItmanStateDAO")
    private EgovItmanStateDAO egovItmanStateDAO;

    @Override
    @SuppressWarnings("unchecked")
    public List<EgovItmanStateVO> selectStateList(EgovItmanStateSearchVO searchVO) throws Exception {
        List rawList = egovItmanStateDAO.selectStateList(searchVO);
        return (List<EgovItmanStateVO>) rawList;
    }
    
    @Override
    public int selectStateListTotCnt(EgovItmanStateSearchVO searchVO) throws Exception {
        return egovItmanStateDAO.selectStateListTotCnt(searchVO);
    }
    
    @Override
    public EgovItmanStateVO selectStateDetail(String stIdx) throws Exception {
        return egovItmanStateDAO.selectStateDetail(stIdx);
    }
    
    @Override
    public void insertState(EgovItmanStateVO stateVO) throws Exception {
        egovItmanStateDAO.insertState(stateVO);
    }
    
    @Override
    public void updateState(EgovItmanStateVO vo) throws Exception {
        // 1. 상태 코드가 중복되는지 먼저 확인합니다.
        int duplicateCount = egovItmanStateDAO.checkDuplicateStateCode(vo);
        
        // 2. 중복된 코드가 있다면, EgovBizException을 발생시켜 Controller에 알립니다.
        if (duplicateCount > 0) {
            throw new EgovBizException("직원 상태 코드가 중복입니다. 다시 입력해 주세요.");
        }
        
        // 3. 중복이 없으면, 업데이트를 수행합니다.
        egovItmanStateDAO.updateState(vo);
    }
    
    @Override
    public void deleteState(EgovItmanStateVO stateVO) throws Exception {
        egovItmanStateDAO.deleteState(stateVO);
    }
    
}