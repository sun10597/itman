package egovframework.itman.Estate.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.Estate.service.EgovItmanEstateSearchVO;
import egovframework.itman.Estate.service.EgovItmanEstateVO;

@Repository("egovItmanEstateDAO")
public class EgovItmanEstateDAO extends EgovAbstractMapper {
	public List selectStateList(EgovItmanEstateSearchVO searchVO) {
	    return selectList("egovItmanEstateDAO.selectStateList", searchVO);
	}
    
    public int selectStateListTotCnt(EgovItmanEstateSearchVO searchVO) {
        return (Integer) selectOne("egovItmanEstateDAO.selectStateListTotCnt", searchVO);
    }
    
    public EgovItmanEstateVO selectStateDetail(String stIdx) {
        return (EgovItmanEstateVO) selectOne("egovItmanEstateDAO.selectStateDetail", stIdx);
    }
    
    public void insertState(EgovItmanEstateVO stateVO) {
        insert("egovItmanEstateDAO.insertState", stateVO);
    }
    
    public void updateState(EgovItmanEstateVO stateVO) {
        update("egovItmanEstateDAO.updateState", stateVO);
    }
    
    public void deleteState(EgovItmanEstateVO stateVO) {
        update("egovItmanEstateDAO.deleteState", stateVO);
    }
    public int checkDuplicateStateCode(EgovItmanEstateVO vo) throws Exception {
        return (Integer) selectOne("egovItmanEstateDAO.checkDuplicateStateCode", vo);
    }
}