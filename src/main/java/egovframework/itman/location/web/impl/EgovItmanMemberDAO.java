package egovframework.itman.location.web.impl;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.member.service.EgovItmanMemberVO;

@Repository("egovItmanMemberDAO")
public class EgovItmanMemberDAO extends EgovAbstractMapper {

	public EgovItmanMemberVO selectMember(EgovItmanMemberVO egovItmanMemberVO) {
		return selectOne("egovItmanMemberDAO.selectMember", egovItmanMemberVO);
	}
}
