package egovframework.itman.group.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;

@Service("egovItmanGroupService")
public class EgovItmanGroupServiceImpl implements EgovItmanGroupService{

	@Resource(name="egovItmanGroupDAO")
	EgovItmanGroupDAO egovItmanGroupDAO;
	
	public List<EgovItmanGroupVO> selectGroupList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanGroupDAO.selectGroupList(egovItmanGroupVO);
	}
}
