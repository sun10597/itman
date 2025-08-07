package egovframework.itman.employee.service.impl;

import java.util.List;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.employee.service.EgovItmanEmployeeDivisionVO;
import egovframework.itman.employee.service.EgovItmanEmployeePositionVO;
import egovframework.itman.employee.service.EgovItmanEmployeeStateVO;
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

	public void insertDivision(EgovItmanEmployeeDivisionVO divisionVO) {
		// TODO Auto-generated method stub
		
	}
	public void insertPosition(EgovItmanEmployeePositionVO positionVO) {
	    insert("EgovItmanEmployeeDAO.insertPosition", positionVO);
	}
	public void insertState(EgovItmanEmployeeStateVO stateVO) {
	    insert("EgovItmanEmployeeDAO.insertState", stateVO);
	}
	
}