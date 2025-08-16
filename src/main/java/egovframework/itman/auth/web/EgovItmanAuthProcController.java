package egovframework.itman.auth.web;

import static egovframework.itman.cmm.util.EgovItmanCmsCommonUtil.alertMove;

import java.text.SimpleDateFormat;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import egovframework.itman.auth.service.EgovItmanAuthProcService;
import egovframework.itman.auth.service.EgovitmanEmailCodeVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanAuthProcController {
	
	@Autowired
	private EgovItmanAuthProcService egovItmanLoginProcService;
	
	@Autowired
	private PasswordEncoder pEncoder;
	
	@RequestMapping("/user/sendEmailProc.do")
	public String sendEmailProc(EgovItmanMemberVO vo, 
			@RequestParam("mode") String mode,  
			@RequestParam(value="userphone1", required=false) String p1,
            @RequestParam(value="userphone2", required=false) String p2,
            @RequestParam(value="userphone3", required=false) String p3,
            RedirectAttributes redirectAttributes,
            HttpSession session) {
		
		// 번호 등록
	    if (vo.getMemTel()==null || vo.getMemTel().isEmpty()) {
            vo.setMemTel(p1 + p2 + p3);
        }

        // 1) 이메일 중복 체크
	    if ("회원가입".equals(mode)) {
	        if (egovItmanLoginProcService.isEmailExists(vo.getMemMail())) {
	        	redirectAttributes.addFlashAttribute("errorMessage", "중복된 이메일입니다.");
	            return "redirect:/user/join02.do";
	        }
	    } else if ("비밀번호찾기".equals(mode)) {
	        if (!egovItmanLoginProcService.isEmailExists(vo.getMemMail())) {
	        	redirectAttributes.addFlashAttribute("errorMessage", "해당 이메일로 등록된 회원이 없습니다.");
	        	return "redirect:/user/findPass.do?error=1";
	        }
	    }

        // 2) 서비스 호출: 인증번호 생성 → DB INSERT → 메일 전송
        EgovitmanEmailCodeVO procVO = egovItmanLoginProcService.sendEmailCode(vo, mode);

        // 3) 뷰로 넘길 모델
        redirectAttributes.addFlashAttribute("userVO",  vo);
        redirectAttributes.addFlashAttribute("procVO",  procVO);   // ecNum, ecMode, regDate 포함
        redirectAttributes.addFlashAttribute("mode",    mode);
        
        return "redirect:/user/certPass.do";
	}
	
	@PostMapping("/user/idCheck.do")
	@ResponseBody
	public String idCheck(@RequestParam("id") String email) {
		
	    if (email == null || email.trim().isEmpty()) return "2"; // 입력 안 함
	    if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) return "2"; // 이메일 형식 오류

	    boolean exists = egovItmanLoginProcService.isEmailExists(email);
	    return exists ? "1" : "0"; // 1=중복, 0=사용 가능
	}

	@RequestMapping("/user/joinProc.do")
	public String joinProc(EgovItmanMemberVO vo, RedirectAttributes rdab,
			  @RequestParam("verCode") String verCode,
              @RequestParam("ecNum") String ecNum,
              @RequestParam("regDate") String regDate) {
		
		try {	
			if(!verCode.equals(ecNum)) {
				rdab.addFlashAttribute("error", "인증번호가 일치하지 않습니다.");
				return "redirect:/user/certPass.do";
			}
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
	        long regdate = sdf.parse(regDate).getTime();
	        long now = System.currentTimeMillis();
	        
	        if (now - regdate > 1000 * 60 * 5) { // 5분 초과
	            rdab.addFlashAttribute("error", "인증 유효 시간이 초과되었습니다.");
	            return "redirect:/user/certPass.do";
	        }
	        
			String hash = pEncoder.encode(vo.getMemPw());
			vo.setMemPw(hash);
			
			int result = egovItmanLoginProcService.insertUser(vo);
			if(result > 0) {
				rdab.addFlashAttribute("memName", vo.getMemName());
				return "redirect:/user/join03.do";
			} else {
				rdab.addFlashAttribute("error", "가입에 실패했습니다. 잠시 후 다시 시도해주세요.");
				return "redirect:/user/join02.do";
			}
		} catch (Exception e){
			e.printStackTrace();
			rdab.addFlashAttribute("error", "가입에 실패했습니다. 잠시 후 다시 시도해주세요.");
			return "redirect:/user/join02.do";
			
		}
	}
	
	
	@RequestMapping("/user/loginProc.do")
	public String loginProc(
			@RequestParam String memMail,
			@RequestParam String memPw,
			HttpSession session,
			Model model) {
		
		EgovItmanMemberVO vo = egovItmanLoginProcService.loginProc(memMail, memPw);
		if(vo != null) {
			session.setAttribute("memMail", vo.getMemMail());
			session.setAttribute("memPW", vo.getMemPw());
			session.setAttribute("memIdx", vo.getMemIdx());
			session.setAttribute("memName", vo.getMemName());
			return "redirect:/index.do";
		} else {
			return alertMove(model, "아이디 또는 패스워드가 일치하지 않습니다.", "/user/login.do");
		}
	}
	
	@RequestMapping("/user/logoutProc.do")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/index.do";
	}
	
	@RequestMapping("/user/findEmailProc.do")
	public String findEmailProc(
			@RequestParam(value="memName") String memName,
			@RequestParam(value="userphone1") String p1,
            @RequestParam(value="userphone2") String p2,
            @RequestParam(value="userphone3") String p3,
            RedirectAttributes rdab) {
		
		String memTel = (p1 + p2 + p3);
		EgovItmanMemberVO vo = egovItmanLoginProcService.findEmail(memName, memTel);
		
		if(vo != null) {
			rdab.addFlashAttribute("memMail", vo.getMemMail());
			return "redirect:/user/compEmail.do";
		} else {
			return "redirect:/user/findEmail.do?error=Y";
		}
	}
	
	@RequestMapping("/user/findPassProc.do")
	public String findPass(
			@RequestParam("mode") String mode,
			@RequestParam(value="memName") String memName,
			@RequestParam(value="memMail") String memMail,
			@RequestParam(value="userphone1") String p1,
            @RequestParam(value="userphone2") String p2,
            @RequestParam(value="userphone3") String p3,
            RedirectAttributes rdab,
            HttpSession session) {
		
		String memTel = (p1 + p2 + p3);
		EgovItmanMemberVO vo = egovItmanLoginProcService.findPass(memName, memMail, memTel);
		
		if(vo != null) {
			rdab.addAttribute("memName", memName);
			rdab.addAttribute("memMail", memMail);
			rdab.addAttribute("memTel", memTel);
			rdab.addAttribute("mode", mode);
			session.setAttribute("memIdx", vo.getMemIdx());
			
			return "redirect:/user/sendEmailProc.do";
		} else {
			rdab.addFlashAttribute("errorMessage", "일치하는 회원이 없습니다.");
			return "redirect:/user/findPass.do?error=1";
		}
	}
	
	@RequestMapping("/user/changePassProc.do")
	public String compPass(
	    @RequestParam("memPw") String memPw,
	    @RequestParam("memPwCh") String memPwCh,
	    @RequestParam("memIdx") String memIdx,
	    HttpSession session,
	    RedirectAttributes rdab) {

		if(!memPw.equals(memPwCh)) {
			rdab.addFlashAttribute("msg", "비밀번호가 일치하지 않습니다!");
			return "redirect:/user/compPass.do";			
		}
		
		EgovItmanMemberVO vo = egovItmanLoginProcService.selectUserByIdx(memIdx);
		String beforeMemPw = vo.getMemPw();
		if(pEncoder.matches(memPw, beforeMemPw)) {
			rdab.addFlashAttribute("msg", "기존 비밀번호와 같은 비밀번호는 사용할 수 없습니다.");
			return "redirect:/user/compPass.do";
		}
		String hash = pEncoder.encode(memPw);
		int result = egovItmanLoginProcService.updateUserPw(memIdx, hash);
		
		if(result > 0) {
			rdab.addFlashAttribute("msg", "비밀번호 변경이 완료되었습니다.");
			return "redirect:/user/login.do";
		} else {
			rdab.addFlashAttribute("msg", "변경에 실패했습니다. 잠시 후 다시 시도해주세요");
			return "redirect:/user/compPass.do";
		}
	}
	
	@RequestMapping("/user/mypage/changePassProc.do")
	public String changePassProc(
			@RequestParam("beforePw") String beforePw,
			@RequestParam("memPw") String memPw,
			HttpSession session,
			RedirectAttributes rdab
			) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		EgovItmanMemberVO vo = egovItmanLoginProcService.selectUserByIdx(memIdx);
		String MemPwInDB = vo.getMemPw();
		if(pEncoder.matches(beforePw, MemPwInDB)) {
				
			String hash = pEncoder.encode(memPw);
			int result = egovItmanLoginProcService.updateUserPw(memIdx, hash);
			
			if(result > 0) {
				rdab.addFlashAttribute("msg", "비밀번호 변경이 완료되었습니다.");
			}
			return "redirect:/user/login.do";
			
		} else {
			rdab.addFlashAttribute("msg", "현재 비밀번호가 맞지 않습니다.");
			return "redirect:/user/changePass.do";
		}
	}
	 
}
