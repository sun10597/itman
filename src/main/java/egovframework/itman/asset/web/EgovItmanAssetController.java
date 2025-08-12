package egovframework.itman.asset.web;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;
import egovframework.itman.asset.log.service.EgovItmanAssetLogService;
import egovframework.itman.asset.log.service.EgovItmanAssetLogVO;
import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.division.service.EgovItmanDivisionService;
import egovframework.itman.employee.service.EgovItmanEmployeeService;
import egovframework.itman.employee.service.EgovItmanEmployeeVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.member.service.EgovItmanMemberVO;
import egovframework.itman.state.service.EgovItmanStateService;
import egovframework.itman.state.service.EgovItmanStateVO;
import egovframework.itman.supplier.service.EgovItmanSupplierService;
import egovframework.itman.supplier.service.EgovItmanSupplierVO;

@Controller
public class EgovItmanAssetController {

	@Resource(name = "egovItmanAssetService")
	EgovItmanAssetService egovItmanAssetService;
	
	@Resource(name = "egovItmanGroupService")
	EgovItmanGroupService egovItmanGroupService;
	
	@Resource(name = "egovItmanAssetCategoryService")
	EgovItmanAssetCategoryService egovItmanAssetCategoryService;
	
	@Resource(name = "egovItmanStateService")
	EgovItmanStateService egovItmanStateService;
	
	@Resource(name = "egovItmanSupplierService")
	EgovItmanSupplierService egovItmanSupplierService;

	@Resource(name = "egovItmanEmployeeService")
	EgovItmanEmployeeService egovItmanEmployeeService;

	@Resource(name = "egovItmanDivisionService")
	EgovItmanDivisionService egovItmanDivisionService;
	
	@Resource(name = "egovItmanAssetLogService")
	EgovItmanAssetLogService egovItmanAssetLogService;
	
	@RequestMapping("ingroup/assetList.do")
	public String assetList(
			EgovItmanAssetVO egovItmanAssetVO,
			EgovItmanGroupVO egovItmanGroupVO, 
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		egovItmanGroupVO.setGroIdx(groIdx);
		EgovItmanGroupVO groupVO = egovItmanGroupService.selectGroup(egovItmanGroupVO);
		model.addAttribute("groupVO", groupVO);
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		// 페이징
		PaginationInfo paginationInfo = new PaginationInfo();
		paginationInfo.setCurrentPageNo(egovItmanAssetVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(egovItmanAssetVO.getRecordCountPerPage());
		paginationInfo.setPageSize(egovItmanAssetVO.getPageSize());

		egovItmanAssetVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		egovItmanAssetVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
		
		egovItmanAssetVO.setGroIdx(groIdx);
		List<EgovItmanAssetVO> assetList = egovItmanAssetService.selectAssetList(egovItmanAssetVO);
		model.addAttribute("assetList", assetList);
		
		int totCnt = egovItmanAssetService.selectAssetListTotCnt(egovItmanAssetVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);
		
		return "itman/ingroup/assetList";
	}
	
	@RequestMapping("ingroup/assetWrite.do")
	public String assetsWrite(
			Model model,
			HttpSession session
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		
		EgovItmanGroupVO egovItmanGroupVO = new EgovItmanGroupVO();
		egovItmanGroupVO.setGroIdx(groIdx);		
		model.addAttribute("groIdx", groIdx);
		
		List<EgovItmanAssetCategoryVO> assetCategoryList = egovItmanAssetCategoryService.selectAssetCategoryList(egovItmanGroupVO);
		model.addAttribute("assetCategoryList", assetCategoryList);
		
		List<EgovItmanStateVO> stateList = egovItmanStateService.selectStateList(egovItmanGroupVO);
		model.addAttribute("stateList", stateList);
		
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("groIdx",groIdx);
		List<EgovItmanSupplierVO> supplierList = egovItmanSupplierService.selectSupplierList(paramMap);
		model.addAttribute("supplierList", supplierList);
		
		return "itman/ingroup/assetWrite";
	}
	
	@RequestMapping("ingroup/igProcess/assetWriteProc.do")
	public String assetWriteProc(
			EgovItmanAssetVO egovItmanAssetVO,
			@RequestParam("groIdx") String groIdx,
			HttpSession session,
			RedirectAttributes redirectAttributes,
			@RequestParam("uploadFile") MultipartFile file,
            HttpServletRequest request,
            EgovItmanAssetLogVO egovItmanAssetLogVO
            ) throws Exception{
		
		String savedFileName = "";

		if (!file.isEmpty()) {
			// 이미지 업로드 경로: C:/eGovFrameDev-4.3.1-64bit/workspace-egov/.metadata/.plugins/org.eclipse.wst.server.core/tmp0/wtpwebapps/DRINK/upload/group
	        String uploadPath = request.getServletContext().getRealPath("/upload/asset");
	        File uploadDir = new File(uploadPath);
	        if (!uploadDir.exists()) uploadDir.mkdirs();

	        String originalFilename = file.getOriginalFilename();
	        savedFileName = UUID.randomUUID().toString() + "_" + originalFilename;
	        File target = new File(uploadPath, savedFileName);
	        file.transferTo(target);
	    }
		
		egovItmanAssetVO.setImage(savedFileName); // DB에는 파일명만 저장
		
		String regIdx = (String) session.getAttribute("memIdx");
		egovItmanAssetVO.setRegIdx(regIdx);
		egovItmanAssetVO.setGroIdx(groIdx);
		
		int result = egovItmanAssetService.insertAsset(egovItmanAssetVO);
		
		if (result == 1) {
			// Insert asset log: 생성/자산
			EgovItmanAssetVO inserted = egovItmanAssetService.selectAssetByUlid(egovItmanAssetVO.getAssUlid());
			if (inserted != null) {
				egovItmanAssetLogVO.setAssIdx(inserted.getAssIdx());
				egovItmanAssetLogVO.setAssNameLog(inserted.getAssName());
				egovItmanAssetLogVO.setAlType("생성");
				egovItmanAssetLogVO.setAlCat("자산");
				egovItmanAssetLogVO.setRegIdx(regIdx);
				egovItmanAssetLogVO.setRegIp(request.getRemoteAddr());
				egovItmanAssetLogService.insertLog(egovItmanAssetLogVO);
			}
			redirectAttributes.addFlashAttribute("msg", "자산이 추가되었습니다.");
		} else if (result == 0) {
			redirectAttributes.addFlashAttribute("msg", "자산 추가가 취소되었습니다.");
		}
		redirectAttributes.addAttribute("groIdx", groIdx);
		
//		EgovItmanAssetVO resultAssetVO = egovItmanAssetService.selectAsset(regIdx) 
//		
//		egovItmanAssetLogVO.setEgovItmanAssetVO(resultAssetVO);
//		
//		egovItmanAssetLogService.insertLog(egovItmanAssetLogVO);
		
		return "redirect:/ingroup/assetWrite.do";
	}
	
	@RequestMapping("/ingroup/assetView.do")
	public String assetView(
			@RequestParam("assIdx") String assIdx,
			EgovItmanGroupVO egovItmanGroupVO, 
			EgovItmanMemberVO egovItmanMemberVO,
			HttpSession session,
			Model model
			) {
		
		String groIdx = (String) session.getAttribute("groIdx");
		egovItmanGroupVO.setGroIdx(groIdx);
		EgovItmanGroupVO groupVO = egovItmanGroupService.selectGroup(egovItmanGroupVO);
		model.addAttribute("groupVO", groupVO);
		
		String memIdx = (String) session.getAttribute("memIdx");
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		EgovItmanAssetVO assetVO = egovItmanAssetService.selectAsset(assIdx);
		model.addAttribute("assetVO", assetVO);
		
		return "itman/ingroup/assetView";
	}
	
	@RequestMapping("/popup/asset/contAssetDel.do")
	public String conAssetDel(
			@RequestParam("assIdx") String assIdx,
			Model model
			) {
		
		EgovItmanAssetVO assetVO = egovItmanAssetService.selectAsset(assIdx);
		model.addAttribute("assetVO", assetVO);
		
		return "itman/popup/asset/contAssetDel";
	}
	
	@RequestMapping(value="/ppProcess/contAssetDelProc.do", produces = "text/html; charset=UTF-8")
	@ResponseBody
	public String contAssetDelProc(
			@RequestParam("assIdx") String assIdx,
			HttpSession session,
			HttpServletRequest request) {
		
		String memIdx = (String) session.getAttribute("memIdx");
		Map<String, Object> params = new HashMap<>();
		params.put("assIdx", assIdx);
		params.put("memIdx", memIdx);
		int result = egovItmanAssetService.deleteAsset(params);
		
		if (result == 1) {
			String contextPath = request.getContextPath();
			return "<script>"
					+ "alert('자산을 성공적으로 삭제하였습니다.');"
					+ "opener.parent.location.href='" + contextPath + "/ingroup/assetList.do';"
					+ "window.close();"
					+ "</script>";
		} else if (result == 0) {
			
			return "<script>"
					+ "alert('자산 삭제에 실패하였습니다.');"
					+ "history.go(-1);"
					+ "</script>";
		}
		return "";
	}
	
	@RequestMapping(value="ingroup/assetAutoUlidProc.do", produces = "application/json; charset=UTF-8")
	@ResponseBody
	public String assetAutoUlidProc(
			@RequestParam("groIdx") String groIdx,
			@RequestParam("assCatIdx") String assCatIdx,
			@RequestParam("empIdx") String empIdx
			) {
		try {
			if (groIdx == null || groIdx.isEmpty() || assCatIdx == null || assCatIdx.isEmpty() || empIdx == null || empIdx.isEmpty()) {
				return "{\"status\":\"error\",\"message\":\"필수 파라미터 누락\"}";
			}

			// 1) Category code
			Map<String, Object> param = new HashMap<>();
			param.put("groIdx", groIdx);
			param.put("assCatIdx", assCatIdx);
			String catCode = egovItmanAssetCategoryService.selectAssetCategoryCode(param);

			// 2) Employee num and division idx
			Map<String, Object> empParam = new HashMap<>();
			empParam.put("groIdx", groIdx);
			empParam.put("empIdx", empIdx);
			EgovItmanEmployeeVO empVO = egovItmanEmployeeService.selectEmploBasicByGroup(empParam);
			String empNum = empVO != null ? empVO.getEmpNum() : null;
			String divIdx = empVO != null ? empVO.getDivIdx() : null;

			// 3) Division code
			Map<String, Object> divParam = new HashMap<>();
			divParam.put("groIdx", groIdx);
			divParam.put("divIdx", divIdx);
			String divCode = egovItmanDivisionService.selectDivisionCode(divParam);

			if (catCode == null || divCode == null || empNum == null) {
				return "{\"status\":\"error\",\"message\":\"코드 조회 실패\"}";
			}

			String baseUlid = catCode + "-" + divCode + "-" + empNum;

			Map<String, Object> ulidParam = new HashMap<>();
			ulidParam.put("groIdx", groIdx);
			ulidParam.put("baseUlid", baseUlid);
			String nextUlid = egovItmanAssetService.selectNextUlid(ulidParam);

			if (nextUlid == null || nextUlid.isEmpty()) {
				return "{\"status\":\"error\",\"message\":\"ULID 생성 실패\"}";
			}

			return "{\"status\":\"success\",\"assUlid\":\"" + nextUlid + "\"}";
		} catch (Exception e) {
			return "{\"status\":\"error\",\"message\":\"서버 오류\"}";
		}
	}
}