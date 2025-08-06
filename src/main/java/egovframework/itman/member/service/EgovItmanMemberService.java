package egovframework.itman.member.service;

public interface EgovItmanMemberService {

	EgovItmanMemberVO selectMember(EgovItmanMemberVO egovItmanMemberVO);

	EgovItmanMemberVO selectPhoneEdit(String memIdx);

	void updateMember(EgovItmanMemberVO memberVO);

	int updateDelYn(String memIdx);
}
