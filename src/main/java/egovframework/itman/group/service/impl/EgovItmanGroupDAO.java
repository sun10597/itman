package egovframework.itman.group.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.group.service.EgovItmanGroupVO;

@Repository("egovItmanGroupDAO")
public class EgovItmanGroupDAO extends EgovAbstractMapper {

	public List<EgovItmanGroupVO> selectGroupList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanGroupDAO.selectGroupList", egovItmanGroupVO);
	}
}
