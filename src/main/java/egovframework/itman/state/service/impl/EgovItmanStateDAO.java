package egovframework.itman.state.service.impl;

import java.util.List;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;
import egovframework.itman.state.service.EgovItmanStateSearchVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Repository("egovItmanStateDAO")
public class EgovItmanStateDAO extends EgovAbstractMapper {
	public List selectStateList(EgovItmanStateSearchVO searchVO) {
	    return selectList("egovItmanStateDAO.selectStateList", searchVO);
	}
    
    public int selectStateListTotCnt(EgovItmanStateSearchVO searchVO) {
        return (Integer) selectOne("egovItmanStateDAO.selectStateListTotCnt", searchVO);
    }
    
    public EgovItmanStateVO selectStateDetail(String stIdx) {
        return (EgovItmanStateVO) selectOne("egovItmanStateDAO.selectStateDetail", stIdx);
    }
    
    public void insertState(EgovItmanStateVO stateVO) {
        insert("egovItmanStateDAO.insertState", stateVO);
    }
    
    public void updateState(EgovItmanStateVO stateVO) {
        update("egovItmanStateDAO.updateState", stateVO);
    }
    
    public void deleteState(EgovItmanStateVO stateVO) {
        update("egovItmanStateDAO.deleteState", stateVO);
    }
    public int checkDuplicateStateCode(EgovItmanStateVO vo) throws Exception {
        return (Integer) selectOne("egovItmanStateDAO.checkDuplicateStateCode", vo);
    }
}