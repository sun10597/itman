package egovframework.itman.employee.service;

import java.util.List;
import egovframework.itman.group.service.EgovItmanGroupVO; // import 추가

public interface EgovItmanEmployeeService {

    /** 직원 목록 조회 */
    List<?> selectEmploList(EgovItmnaEmployeeSearchVO searchVO) throws Exception;

    /** 직원 목록 총 개수 조회 */
    int selectEmploListTotCnt(EgovItmnaEmployeeSearchVO searchVO) throws Exception;

    /** 그룹 내 직원 수 조회 */
    int countEmployeeInGroup(EgovItmanGroupVO groupVO);
    
    void insertDivision(EgovItmanEmployeeDivisionVO divisionVO) throws Exception;
    void insertPosition(EgovItmanEmployeePositionVO positionVO) throws Exception;
    void insertState(EgovItmanEmployeeStateVO stateVO) throws Exception;
    List<?> selectDivisionList(String groIdx) throws Exception;

    List<?> selectPositionList(String groIdx) throws Exception;

    List<?> selectStateList(String groIdx) throws Exception;
    void insertEmplo(EgovItmanEmployeeVO emploVO) throws Exception;

	List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO);
}