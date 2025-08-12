package egovframework.itman.employee.service.impl;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.employee.service.EgovItmanEmployeeDivisionVO;
import egovframework.itman.employee.service.EgovItmanEmployeePositionVO;
import egovframework.itman.employee.service.EgovItmanEmployeeSearchVO;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeStateVO;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanEmployeeService")
public class EgovItmanEmployeeServiceImpl implements EgovItmanEmployeeService{

	@Resource(name = "egovItmanEmployeeDAO")
	EgovItmanEmployeeDAO egovItmanEmployeeDAO;

	@Override
	public List<?> selectEmploList(EgovItmanEmployeeSearchVO searchVO) throws Exception {
		return egovItmanEmployeeDAO.selectEmploList(searchVO);
	}
	@Override
	public int selectEmploListTotCnt(EgovItmanEmployeeSearchVO searchVO) throws Exception {
		return egovItmanEmployeeDAO.selectEmploListTotCnt(searchVO);
	}

	@Override
	public void insertDivision(EgovItmanEmployeeDivisionVO divisionVO) throws Exception {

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
	@Override
	public List<?> selectDivisionList(String groIdx) throws Exception {
		return egovItmanEmployeeDAO.selectDivisionList(groIdx);
	}

	@Override
	public List<?> selectPositionList(String groIdx) throws Exception {
		return egovItmanEmployeeDAO.selectPositionList(groIdx);
	}

	@Override
	public List<?> selectStateList(String groIdx) throws Exception {
		return egovItmanEmployeeDAO.selectStateList(groIdx);
	}
	@Override
	public void insertEmplo(EgovItmanEmployeeVO emploVO) throws Exception {
		egovItmanEmployeeDAO.insertEmplo(emploVO);
	}

	@Override
	public int countEmployeeInGroup(EgovItmanGroupVO groupVO) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<EgovItmanEmployeeVO> selectEmployeeList(EgovItmanGroupVO egovItmanGroupVO) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
    public EgovItmanEmployeeVO selectEmploView(String empIdx) throws Exception {
        return egovItmanEmployeeDAO.selectEmploView(empIdx);
    }
    
    @Override
    public List<?> selectEmploAssetList(String empIdx) throws Exception {
        return egovItmanEmployeeDAO.selectEmploAssetList(empIdx);
    }
    @Override
    public void updateEmploNum(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploNum", emploVO);
    }
    @Override
    public void updateEmploName(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploName", emploVO);
    }
    @Override
    public void updateEmploMail(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploMail", emploVO);
    }
    @Override
    public void updateEmploTel(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploTel", emploVO);
    }
    @Override
    public void updateEmploDivision(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploDivision", emploVO);
    }
    @Override
    public void updateEmploPos(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploPos", emploVO);
    }
    @Override
    public void updateEmploState(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.updateEmploState", emploVO);
    }
    @Override
    public void deleteEmplo(EgovItmanEmployeeVO emploVO) throws Exception {
        egovItmanEmployeeDAO.update("egovItmanEmployeeDAO.deleteEmplo", emploVO);
    }

	@Override
	public EgovItmanEmployeeVO selectEmploBasicByGroup(Map<String, Object> params) {
		return egovItmanEmployeeDAO.selectEmploBasicByGroup(params);
	}
}

