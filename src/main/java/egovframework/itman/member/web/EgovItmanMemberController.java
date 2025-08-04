package egovframework.itman.member.web;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.auth.service.EgovItmanLoginProcService;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanMemberController {

	@Autowired
	private EgovItmanLoginProcService egovItmanLoginProcService;
	
	@RequestMapping("/user/mypage.do")
 	public String mypage(HttpSession hSession, Model model) {
	 
     String memIdx = (String) hSession.getAttribute("memIdx");
        if (memIdx != null) {
            EgovItmanMemberVO vo = egovItmanLoginProcService.mypageSelectUser(memIdx);
            model.addAttribute("memName", vo.getMemName());
            model.addAttribute("memMail", vo.getMemMail());
            model.addAttribute("memTel", vo.getMemTel());
        }
        return "itman/user/mypage"; 
    }
}
