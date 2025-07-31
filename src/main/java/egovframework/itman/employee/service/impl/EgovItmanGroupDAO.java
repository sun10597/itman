package egovframework.itman.employee.service.impl;

import java.util.List;
import org.springframework.stereotype.Repository;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper; 
import egovframework.itman.employee.service.EgovItmanGroupVO;

@Repository("EgovItmanGroupDAO")
public class EgovItmanGroupDAO extends EgovAbstractMapper {

    public List<EgovItmanGroupVO> selectEmployeeList(EgovItmanGroupVO searchVO) {
        return selectList("employeeDAO.selectEmployeeList", searchVO);
    }

    public int selectEmployeeListTotCnt(EgovItmanGroupVO searchVO) {
        return selectOne("employeeDAO.selectEmployeeListTotCnt", searchVO);
    }
}