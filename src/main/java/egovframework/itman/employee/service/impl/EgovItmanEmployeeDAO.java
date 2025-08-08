package egovframework.itman.employee.service.impl;

import java.util.List;
import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.employee.service.EgovItmanEmployeeDivisionVO;
import egovframework.itman.employee.service.EgovItmanEmployeePositionVO;
import egovframework.itman.employee.service.EgovItmanEmployeeStateVO;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.employee.service.EgovItmnaEmployeeSearchVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanEmployeeDAO")
public class EgovItmanEmployeeDAO extends EgovAbstractMapper {

    public List<?> selectEmploList(EgovItmnaEmployeeSearchVO searchVO) {
        return selectList("egovItmanEmployeeDAO.selectEmploList", searchVO);
    }

    public int selectEmploListTotCnt(EgovItmnaEmployeeSearchVO searchVO) {
        return (Integer) selectOne("egovItmanEmployeeDAO.selectEmploListTotCnt", searchVO);
    }

    // ▼▼▼ 이 메서드의 내용을 수정합니다 ▼▼▼
    public int countEmployeeInGroup(EgovItmanGroupVO groupVO) {
        // "EgovItmanEmployeeDAO.countEmployeeInGroup" 라는 ID를 가진 SQL을 실행합니다.
        return (Integer) selectOne("EgovItmanEmployeeDAO.countEmployeeInGroup", groupVO);
    }

    public void insertDivision(EgovItmanEmployeeDivisionVO divisionVO) {
        insert("EgovItmanEmployeeDAO.insertDivision", divisionVO);
    }

    public List<?> selectDivisionList(String groIdx) {
        return selectList("EgovItmanEmployeeDAO.selectDivisionList", groIdx);
    }

    public List<?> selectPositionList(String groIdx) {
        return selectList("EgovItmanEmployeeDAO.selectPositionList", groIdx);
    }

    public List<?> selectStateList(String groIdx) {
        return selectList("EgovItmanEmployeeDAO.selectStateList", groIdx);
    }
    public void insertEmplo(EgovItmanEmployeeVO emploVO) {
        insert("EgovItmanEmployeeDAO.insertEmplo", emploVO);
    }
 // 직원 상세 정보 조회
    public EgovItmanEmployeeVO selectEmploView(String empIdx) {
        return (EgovItmanEmployeeVO) selectOne("EgovItmanEmployeeDAO.selectEmploView", empIdx);
    }
    
    // 직원 소유 자산 목록 조회
    public List<?> selectEmploAssetList(String empIdx) {
        return selectList("EgovItmanEmployeeDAO.selectEmploAssetList", empIdx);
    }

    public void insertPosition(EgovItmanEmployeePositionVO positionVO) {
	    insert("egovItmanEmployeeDAO.insertPosition", positionVO);
	}
	public void insertState(EgovItmanEmployeeStateVO stateVO) {
	    insert("egovItmanEmployeeDAO.insertState", stateVO);
	}

	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanEmployeeDAO.selectEmployeeList", egovItmanGroupVO);
	}
}
