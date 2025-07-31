
package egovframework.itman.employee.service;

import java.util.List;

public interface EgovItmanGroupService {

    /**
     * 직원 목록을 조회한다.
     * @param searchVO - 조회할 정보가 담긴 VO
     * @return 직원 목록
     * @exception Exception
     */
    List<EgovItmanGroupVO> selectEmployeeList(EgovItmanGroupVO searchVO) throws Exception;

    /**
     * 직원 총 수를 조회한다.
     * @param searchVO - 조회할 정보가 담긴 VO
     * @return 직원 총 수
     * @exception
     */
    int selectEmployeeListTotCnt(EgovItmanGroupVO searchVO) throws Exception;
}