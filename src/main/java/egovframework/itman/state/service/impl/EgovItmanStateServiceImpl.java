package egovframework.itman.state.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateService;
import egovframework.itman.state.service.EgovItmanStateVO;

@Service("egovItmanStateService")
public class EgovItmanStateServiceImpl implements EgovItmanStateService{

	@Resource(name = "egovItmanStateDAO")
	EgovItmanStateDAO egovItmanStateDAO;
	
	@Override
	public List<EgovItmanStateVO> selectStateList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanStateDAO.selectStateList(egovItmanGroupVO);
	}

	@Override
	public int insertState(EgovItmanStateVO egovItmanStateVO) {
		return egovItmanStateDAO.insertState(egovItmanStateVO);
	}

	
}
