package egovframework.itman.employee.service.impl;

import java.util.List;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

import egovframework.itman.employee.service.EgovItmanEmployeeDivisionVO;
import egovframework.itman.employee.service.EgovItmanEmployeePositionVO;
import egovframework.itman.division.service.EgovItmanDivisionService;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeStateVO;
import egovframework.itman.employee.service.EgovItmnaEmployeeSearchVO;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.position.service.EgovItmanPositionService;
import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;

@Service("egovItmanEmployeeService")
// ▼▼▼ abstract 키워드를 반드시 삭제해야 합니다. ▼▼▼
public class EgovItmanEmployeeServiceImpl extends EgovAbstractServiceImpl implements EgovItmanEmployeeService {

    @Resource(name = "egovItmanEmployeeDAO")
    private EgovItmanEmployeeDAO egovItmanEmployeeDAO;
    
	@Resource(name = "egovItmanEmployeeDAO")
	EgovItmanEmployeeDAO egovItmanEmployeeDAO;

	@Resource(name = "egovItmanDivisionService")
	EgovItmanDivisionService egovItmanDivisionService;

	@Resource(name = "egovItmanPositionService")
	EgovItmanPositionService egovItmanPositionService;

    @Override
    public List<?> selectEmploList(EgovItmnaEmployeeSearchVO searchVO) throws Exception {
        return egovItmanEmployeeDAO.selectEmploList(searchVO);
    }

	@Override
	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);
		
		for (EgovItmanEmployeeVO egovItmanEmployeeVO: employeeList) {
			
			String divName = egovItmanDivisionService.selectDivision(egovItmanEmployeeVO);
			String posName = egovItmanPositionService.selectPosition(egovItmanEmployeeVO);
			
			egovItmanEmployeeVO.setDivName(divName);
			egovItmanEmployeeVO.setPosName(posName);
		}
		
		return employeeList;
	}

	@Override
	public int countEmployeeInGroup(EgovItmanGroupVO egovItmanGroupVO) {
		List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeDAO.selectEmployeeList(egovItmanGroupVO);

		return employeeList.size();
	}

    @Override
    public int selectEmploListTotCnt(EgovItmnaEmployeeSearchVO searchVO) throws Exception {
        return egovItmanEmployeeDAO.selectEmploListTotCnt(searchVO);
    }
    

    // group 기능이 정상 동작하기 위해 필요한 메서드입니다.
    @Override
    public int countEmployeeInGroup(EgovItmanGroupVO groupVO) { // throws Exception 삭제

        try {
            // DAO 호출 시 발생할 수 있는 예외를 try 블록으로 감쌉니다.
            return egovItmanEmployeeDAO.countEmployeeInGroup(groupVO);

        } catch (Exception e) {
            // 만약 DAO에서 예외가 발생하면, 여기서 직접 처리합니다.
            // 예를 들어, 에러 로그를 남기고 0을 반환하여 프로그램이 멈추지 않게 할 수 있습니다.
            egovLogger.error("그룹별 직원 수 조회 중 에러 발생", e);
            return 0; // 또는 throw new EgovBizException("에러 메시지"); 와 같이 런타임 예외로 전환
        }
    }
    @Override
    public void insertDivision(EgovItmanEmployeeDivisionVO divisionVO) throws Exception {
        // 실제 DB insert 처리 (예: DAO 호출)
        egovItmanEmployeeDAO.insertDivision(divisionVO);
    }
    @Override
    public void insertPosition(EgovItmanEmployeePositionVO positionVO) throws Exception {
        egovItmanEmployeeDAO.insertPosition(positionVO);
    }
    @Override
    public void insertState(EgovItmanEmployeeStateVO stateVO) throws Exception {
        egovItmanEmployeeDAO.insertState(stateVO);
    }

}