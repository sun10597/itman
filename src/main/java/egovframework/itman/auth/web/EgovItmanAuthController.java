package egovframework.itman.auth.web;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanAuthController {

    @RequestMapping("/user/login.do")
	public String userLogin() {
    	
		return "itman/user/login";
	}

	@RequestMapping("/user/join01.do")
	public String userJoin01() {
		
		return "itman/user/join01";
	}
	
	@RequestMapping("/user/join02.do")
	public String userJoin02() {
		
		return "itman/user/join02";
	}
	
	@RequestMapping("/user/certPass.do")
	public String certPass() {
		
		return "itman/user/certPass";
	}
	
	@RequestMapping("/user/join03.do")
	public String userJoin03() {
		
		return "itman/user/join03";
	}
	
	@RequestMapping("/user/findEmail.do")
	public String findEmail() {
		
		return "itman/user/findEmail";
	}
	
	@RequestMapping("/user/compEmail.do")
	public String CompEmail() {
		
		return "itman/user/compEmail";
	}
	
	@RequestMapping("/user/findPass.do")
	public String findPass() {
		
		return "itman/user/findPass";
	}
	
	@RequestMapping("/user/compPass.do")
	public String compPass(EgovItmanMemberVO vo, HttpSession hsession) {
		
		return "itman/user/compPass";
	}
	
	@RequestMapping("/user/changePass.do")
	public String changePass(
			RedirectAttributes rdab,
			HttpSession hsession) {
		String memIdx = (String) hsession.getAttribute("memIdx");
		 if (memIdx == null) {
	           	rdab.addFlashAttribute("msg", "로그인 후 이용해주세요.");
				return "redirect:/user/login.do";
	        } else {
		return "itman/user/changePass";
	        }
	}
}
