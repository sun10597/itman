// EmployeeServiceImpl.java
package egovframework.itman.employee.service.impl;

import java.util.List;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import egovframework.itman.employee.service.EgovItmanGroupService;
import egovframework.itman.employee.service.EgovItmanGroupVO;

@Service("employeeService")
public class EgovItmanGroupServiceImpl implements EgovItmanGroupService {

    // DAO를 주입받습니다.
    @Resource(name = "employeeDAO")
    private EgovItmanGroupDAO employeeDAO;

    @Override
    public List<EgovItmanGroupVO> selectEmployeeList(EgovItmanGroupVO searchVO) throws Exception {
        return employeeDAO.selectEmployeeList(searchVO);
    }

    @Override
    public int selectEmployeeListTotCnt(EgovItmanGroupVO searchVO) throws Exception {
        return employeeDAO.selectEmployeeListTotCnt(searchVO);
    }
}