package egovframework.itman.member.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.member.service.EgovItmanMemberService;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanMemberController {

	@Resource(name = "egovItmanMemberService")
	EgovItmanMemberService egovItmanMemberService;
	
	@RequestMapping("html/user/mypage.do")
	public String mypage(HttpSession session, Model model) {
		
//		session -> service -> model
		EgovItmanMemberVO egovItmanMemberVo = (EgovItmanMemberVO) session.getAttribute("egovItmanMemberVo");
		
		System.err.println("egovItmanMemberVo.getMemIdx(): " + egovItmanMemberVo.getMemIdx());
		System.err.println("egovItmanMemberVo.getMemIdx(): " + egovItmanMemberVo.getMemIdx());
		System.err.println("egovItmanMemberVo.getMemIdx(): " + egovItmanMemberVo.getMemIdx());
		System.err.println("egovItmanMemberVo.getMemIdx(): " + egovItmanMemberVo.getMemIdx());
		System.err.println("egovItmanMemberVo.getMemIdx(): " + egovItmanMemberVo.getMemIdx());
		
		EgovItmanMemberVO resultVO = egovItmanMemberService.selectMember(egovItmanMemberVo);
		
		System.err.println("resultVO.getMemName()" + resultVO.getMemName());
		System.err.println("resultVO.getMemName()" + resultVO.getMemName());
		System.err.println("resultVO.getMemName()" + resultVO.getMemName());
		System.err.println("resultVO.getMemName()" + resultVO.getMemName());
		System.err.println("resultVO.getMemName()" + resultVO.getMemName());
		
		model.addAttribute("resultVO", resultVO);
		
		return "itman/html/user/mypage";
	}
}
