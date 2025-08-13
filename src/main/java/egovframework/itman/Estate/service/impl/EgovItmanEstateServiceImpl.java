package egovframework.itman.Estate.service.impl;

import java.util.List;
import javax.annotation.Resource;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.egovframe.rte.fdl.cmmn.exception.EgovBizException;
import org.springframework.stereotype.Service;

import egovframework.itman.Estate.service.EgovItmanEstateSearchVO;
import egovframework.itman.Estate.service.EgovItmanEstateService;
import egovframework.itman.Estate.service.EgovItmanEstateVO;

@Service("EgovItmanEstateService")
public class EgovItmanEstateServiceImpl extends EgovAbstractServiceImpl implements EgovItmanEstateService {
    
    @Resource(name = "EgovItmanEstateDAO")
    private EgovItmanEstateDAO EgovItmanEstateDAO;

    @Override
    @SuppressWarnings("unchecked")
    public List<EgovItmanEstateVO> selectStateList(EgovItmanEstateSearchVO searchVO) throws Exception {
        List rawList = EgovItmanEstateDAO.selectStateList(searchVO);
        return (List<EgovItmanEstateVO>) rawList;
    }
    
    @Override
    public int selectStateListTotCnt(EgovItmanEstateSearchVO searchVO) throws Exception {
        return EgovItmanEstateDAO.selectStateListTotCnt(searchVO);
    }
    
    @Override
    public EgovItmanEstateVO selectStateDetail(String stIdx) throws Exception {
        return EgovItmanEstateDAO.selectStateDetail(stIdx);
    }
    
    @Override
    public void insertState(EgovItmanEstateVO stateVO) throws Exception {
        EgovItmanEstateDAO.insertState(stateVO);
    }
    
    @Override
    public void updateState(EgovItmanEstateVO vo) throws Exception {
        // 1. 상태 코드가 중복되는지 먼저 확인합니다.
        int duplicateCount = EgovItmanEstateDAO.checkDuplicateStateCode(vo);
        
        // 2. 중복된 코드가 있다면, EgovBizException을 발생시켜 Controller에 알립니다.
        if (duplicateCount > 0) {
            throw new EgovBizException("직원 상태 코드가 중복입니다. 다시 입력해 주세요.");
        }
        
        // 3. 중복이 없으면, 업데이트를 수행합니다.
        EgovItmanEstateDAO.updateState(vo);
    }
    
    @Override
    public void deleteState(EgovItmanEstateVO stateVO) throws Exception {
        EgovItmanEstateDAO.deleteState(stateVO);
    }
    
}