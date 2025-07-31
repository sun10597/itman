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

	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
	@Resource(name="egovItmanAssetService")
	EgovItmanAssetService egovItmanAssetService;
	
	@Resource(name="egovItmanEmployeeService")
	EgovItmanEmployeeService egovItmanEmployeeService;

	@RequestMapping("/html/group.do")
	public String group(EgovItmanGroupVO egovItmanGroupVO, Model model, HttpSession session) {
		
		/**
		 * login 기능의 session과 결합 시 egovItmanMemberVoTemp를 대체해야함!
		 */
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
		
		session.setAttribute("egovItmanMemberVoTemp", egovItmanMemberVoTemp);
		
		EgovItmanMemberVO egovItmanMemberVo = (EgovItmanMemberVO) session.getAttribute("egovItmanMemberVoTemp");
		
		if (egovItmanMemberVo != null) {
			egovItmanGroupVO.setGroOwnerIdx(egovItmanMemberVo.getMemIdx());
		}
		
		List<EgovItmanGroupVO> resultList = egovItmanGroupService.selectGroupList(egovItmanGroupVO);

		/**
		 * login 기능의 session과 결합 시 아래 코드를 삭제한다.
		 */
		
		if (resultList == null || resultList.isEmpty()) {
			resultList = new ArrayList<EgovItmanGroupVO>();
			EgovItmanGroupVO group1 = new EgovItmanGroupVO();
			group1.setGroIdx("1");
			group1.setGroName("Dummy Group 1");
			group1.setGroImg("/img/dummy_sample_image-1.png");
			group1.setRegDate(today);
			group1.setRegIdx("888");
			group1.setRegIp("192.168.0.171");
			group1.setDelYn("N");

			EgovItmanGroupVO group2 = new EgovItmanGroupVO();
			group2.setGroIdx("2");
			group2.setGroName("Dummy Group 2");
			group2.setGroImg("/img/dummy_image-2.png");
			group2.setRegDate(today);
			group2.setRegIdx("888");
			group2.setRegIp("192.168.0.171");
			group2.setDelYn("N");

			resultList.add(group1);
			resultList.add(group2);
		}
		
		/**
		 * 아래 코드에서 null에 대한 처리를 try-catch로 하는데, 다른 방법으로 개선할 수 있는지 확인 필요.
		 * null로 인해서 오류 발생한다는 로그를 확인하기 어려움. 오류를 발견하는 방법을 찾아야 함. 
		 */
		
		int acount = 0;
		try {
			List<EgovItmanAssetVO> assetList = egovItmanAssetService.selectAssetList(egovItmanGroupVO);
			acount = assetList.size();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		int ecount = 0;
		try {
			List<EgovItmanEmployeeVO> employeeList = egovItmanEmployeeService.selectEmployeeList(egovItmanGroupVO);
			ecount = employeeList.size();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		model.addAttribute("resultList", resultList);
		model.addAttribute("acount", acount);
		model.addAttribute("ecount", ecount);
		
		return "itman/group";
	}
	
	@RequestMapping("/html/groupProc.do")
	public String groupProc(@RequestParam("id") String id, EgovItmanGroupVO egovItmanGroupVO) {
		
		if ("0".equals(id)) {
			
			return "redirect:/html/ingroup/dashboard.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("1".equals(id)) {
			
			return "redirect:/html/ingroup/assetsList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		} else if ("2".equals(id)) {
			
			return "redirect:/html/ingroup/emploList.do?groIdx=" + egovItmanGroupVO.getGroIdx();
		}
		
		return "";
	}
}