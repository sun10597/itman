package egovframework.itman.login.web;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.itman.login.service.EgovItmanMemberVO;

@Controller
public class EgovItmanLoginController {

    @RequestMapping(value = "itman/index.do")
    public String index(HttpSession hsession, Model model) {
    	
    	boolean isLogin = hsession.getAttribute("memMail") != null;
    	model.addAttribute("isLogin", isLogin);
    	
    	if (isLogin) {
            String memName = (String) hsession.getAttribute("memName");
            model.addAttribute("memName", memName);
        }
    	
        return "itman/index";
    }
    
    @RequestMapping("/itman/user/login.do")
	public String userLogin() {
    	
		return "itman/user/login";
	}

	@RequestMapping("/itman/user/join01.do")
	public String userJoin01() {
		
		return "itman/user/join01";
	}
	
	@RequestMapping("/itman/user/join02.do")
	public String userJoin02() {
		
		return "itman/user/join02";
	}
	
	@RequestMapping("/itman/user/certPass.do")
	public String certPass() {
		
		return "itman/user/certPass";
	}
	
	@RequestMapping("/itman/user/join03.do")
	public String userJoin03() {
		
		return "itman/user/join03";
	}
	
	@RequestMapping("/itman/user/findEmail.do")
	public String findEmail() {
		
		return "itman/user/findEmail";
	}
	
	@RequestMapping("/itman/user/compEmail.do")
	public String CompEmail() {
		
		return "itman/user/compEmail";
	}
	
	@RequestMapping("/itman/user/findPass.do")
	public String findPass() {
		
		return "itman/user/findPass";
	}
	
	@RequestMapping("/itman/user/compPass.do")
	public String compPass(EgovItmanMemberVO vo, HttpSession hsession) {
		
		String memIdx = (String) hsession.getAttribute("memIdx");
		System.err.println("memIdx: " + memIdx);
		System.err.println("memIdx: " + memIdx);
		System.err.println("memIdx: " + memIdx);
		System.err.println("memIdx: " + memIdx);
		
		return "itman/user/compPass";
	}
}
