package egovframework.itman.web;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class EgovItmanController {

	@RequestMapping(value = "/index.do")
    public String index(HttpSession hsession, Model model) {
    	
    	boolean isLogin = hsession.getAttribute("memMail") != null;
    	model.addAttribute("isLogin", isLogin);
    	
    	if (isLogin) {
            String memName = (String) hsession.getAttribute("memName");
            model.addAttribute("memName", memName);
        }
    	
        return "itman/index";
    }
}
