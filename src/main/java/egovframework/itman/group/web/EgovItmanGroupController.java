package egovframework.itman.group.web;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;

@Controller
public class EgovItmanGroupController {

	@Resource(name="egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
	@Resource(name="egovItmanAssetService")
	EgovItmanAssetService egovItmanAssetService;
	
	@Resource(name="egovItmanEmployeeService")
	EgovItmanEmployeeService egovItmanEmployeeService;

	@RequestMapping("/html/group.do")
	public String group(Model model, HttpSession session) {
		
//		user persona
		EgovItmanMemberVO egovItmanMemberVoTemp = new EgovItmanMemberVO();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String today = sdf.format(new Date());
		
		egovItmanMemberVoTemp.setMemIdx("888");
		egovItmanMemberVoTemp.setMemName("테스트이름");
		egovItmanMemberVoTemp.setMemMail("example@example.com");
		egovItmanMemberVoTemp.setMemPw("tempPw");
		egovItmanMemberVoTemp.setMemTel("010-8888-8888");
		egovItmanMemberVoTemp.setRegDate(today);
		egovItmanMemberVoTemp.setModDate(null);
		egovItmanMemberVoTemp.setDelYn("N");
		egovItmanMemberVoTemp.setDelDate(null);
		
//		user persona의 session 설정
		session.setAttribute("egovItmanMemberVo", egovItmanMemberVoTemp);
		
		EgovItmanMemberVO egovItmanMemberVo = (EgovItmanMemberVO) session.getAttribute("egovItmanMemberVo");
		
//		null 처리 (유저가 로그인하지 않은 경우) 개선 필요
//		if (egovItmanMemberVo == null) {
//			model.addAttribute("message", "로그인이 필요합니다.");
//			model.addAttribute("redirectUrl", "/html/html.do");
//			return "redirectWithMessage"; // 메시지를 보여주고 리디렉트하는 공통 JSP 또는 처리 핸들러
//		} else {
//			egovItmanGroupVO.setGroOwnerIdx(egovItmanMemberVo.getMemIdx());
//		}

		List<EgovItmanGroupVO> resultList = egovItmanGroupService.selectGroupList(egovItmanMemberVo);
		
		model.addAttribute("resultList", resultList);
		
		return "itman/html/group";
	}
	
	@RequestMapping("/html/groupProc.do")
	public String groupProc(@RequestParam("id") String id, EgovItmanGroupVO egovItmanGroupVO) {
		
		if ("0".equals(id)) {
			
			return "redirect:/html/ingroup/dashboard.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("1".equals(id)) {
			
			return "redirect:/html/ingroup/assetsList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("2".equals(id)) {
			
			return "redirect:/html/ingroup/emploList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("3".equals(id)) {
			
			return "redirect:/html/ingroup/departList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("4".equals(id)) {
			
			return "redirect:/html/ingroup/spotList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("5".equals(id)) {
			
			return "redirect:/html/ingroup/buyList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("6".equals(id)) {
			
			return "redirect:/html/ingroup/locList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		}
		
		return "";
	}

	@RequestMapping("html/popup/addGroup.do")
	public String addGroup() {
		
		return "itman/html/popup/addGroup";
	}
	
	@RequestMapping("html/popup/ppProcess/addGroupProc.do")
public String addGroupProc(EgovItmanGroupVO egovItmanGroupVO, HttpSession session, Model model) {
		
		EgovItmanMemberVO egovItmanMemberVo = (EgovItmanMemberVO) session.getAttribute("egovItmanMemberVo");
		String groOwnerIDx = egovItmanMemberVo.getMemIdx();
		egovItmanGroupVO.setGroOwnerIdx(groOwnerIDx);
		
		int result = egovItmanGroupService.insertGroup(egovItmanGroupVO);
		model.addAttribute("result", result);
		
		return "itman/html/popup/addGroup";
	}
}