package egovframework.itman.employee.service.impl;

import java.util.List;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;
import egovframework.itman.employee.service.EgovItmnaEmployeeSearchVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanEmployeeDAO")
public class EgovItmanEmployeeDAO extends EgovAbstractMapper {

    public List<?> selectEmploList(EgovItmnaEmployeeSearchVO searchVO) {
        return selectList("EgovItmanEmployeeDAO.selectEmploList", searchVO);
    }

    public int selectEmploListTotCnt(EgovItmnaEmployeeSearchVO searchVO) {
        return (Integer) selectOne("EgovItmanEmployeeDAO.selectEmploListTotCnt", searchVO);
    }

	public int countEmployeeInGroup(EgovItmanGroupVO groupVO) {
		// TODO Auto-generated method stub
		return 0;
	}
}