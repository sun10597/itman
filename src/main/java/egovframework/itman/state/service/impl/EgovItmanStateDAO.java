package egovframework.itman.state.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.state.service.EgovItmanStateVO;

@Repository("egovItmanStateDAO")
public class EgovItmanStateDAO extends EgovAbstractMapper{

	public List<EgovItmanStateVO> selectStateList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanStateDAO.selectStateList", egovItmanGroupVO);
	}

	public int insertState(EgovItmanStateVO egovItmanStateVO) {
		return insert("egovItmanStateDAO.insertState", egovItmanStateVO);
	}

	
}
