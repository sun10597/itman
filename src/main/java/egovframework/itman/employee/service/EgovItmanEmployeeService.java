package egovframework.itman.employee.service;

import java.util.List;
import egovframework.itman.group.service.EgovItmanGroupVO; // import 추가

public interface EgovItmanEmployeeService {

    /** 직원 목록 조회 */
    List<?> selectEmploList(EgovItmnaEmployeeSearchVO searchVO) throws Exception;

    /** 직원 목록 총 개수 조회 */
    int selectEmploListTotCnt(EgovItmnaEmployeeSearchVO searchVO) throws Exception;

    /** 그룹 내 직원 수 조회 */
    int countEmployeeInGroup(EgovItmanGroupVO groupVO);;
}