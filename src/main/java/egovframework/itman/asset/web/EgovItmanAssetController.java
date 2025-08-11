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
import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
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
		
		System.err.println("supplierList.size(): " + supplierList.size());
		System.err.println("supplierList.size(): " + supplierList.size());
		System.err.println("supplierList.size(): " + supplierList.size());
		System.err.println("supplierList.size(): " + supplierList.size());
		System.err.println("supplierList.size(): " + supplierList.size());
		
		return "itman/ingroup/assetWrite";
	}
	
	@RequestMapping("ingroup/igProcess/assetWriteProc.do")
	public String assetWriteProc(
			EgovItmanAssetVO egovItmanAssetVO,
			@RequestParam("groIdx") String groIdx,
			HttpSession session,
			RedirectAttributes redirectAttributes,
			@RequestParam("uploadFile") MultipartFile file,
            HttpServletRequest request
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
			redirectAttributes.addFlashAttribute("msg", "자산이 추가되었습니다.");
		} else if (result == 0) {
			redirectAttributes.addFlashAttribute("msg", "자산 추가가 취소되었습니다.");
		}
		redirectAttributes.addAttribute("groIdx", groIdx);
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
}