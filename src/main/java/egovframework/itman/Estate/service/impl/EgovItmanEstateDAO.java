package egovframework.itman.Estate.service.impl;

import java.util.List;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.Estate.service.EgovItmanEstateSearchVO;
import egovframework.itman.Estate.service.EgovItmanEstateVO;

@Repository("EgovItmanEstateDAO")
public class EgovItmanEstateDAO extends EgovAbstractMapper {
	public List selectStateList(EgovItmanEstateSearchVO searchVO) {
	    return selectList("EgovItmanEstateDAO.selectStateList", searchVO);
	}
    
    public int selectStateListTotCnt(EgovItmanEstateSearchVO searchVO) {
        return (Integer) selectOne("EgovItmanEstateDAO.selectStateListTotCnt", searchVO);
    }
    
    public EgovItmanEstateVO selectStateDetail(String stIdx) {
        return (EgovItmanEstateVO) selectOne("EgovItmanEstateDAO.selectStateDetail", stIdx);
    }
    
    public void insertState(EgovItmanEstateVO stateVO) {
        insert("EgovItmanEstateDAO.insertState", stateVO);
    }
    
    public void updateState(EgovItmanEstateVO stateVO) {
        update("EgovItmanEstateDAO.updateState", stateVO);
    }
    
    public void deleteState(EgovItmanEstateVO stateVO) {
        update("EgovItmanEstateDAO.deleteState", stateVO);
    }
    public int checkDuplicateStateCode(EgovItmanEstateVO vo) throws Exception {
        return (Integer) selectOne("EgovItmanEstateDAO.checkDuplicateStateCode", vo);
    }
}