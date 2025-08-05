package egovframework.itman.asset.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import egovframework.itman.asset.category.service.EgovItmanAssetCategoryService;
import egovframework.itman.asset.category.service.EgovItmanAssetCategoryVO;
import egovframework.itman.asset.service.EgovItmanAssetService;
import egovframework.itman.asset.service.EgovItmanAssetVO;
import egovframework.itman.group.service.EgovItmanGroupService;
import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.location.service.EgovItmanLocationService;
import egovframework.itman.location.service.EgovItmanLocationVO;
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
	
	@Resource(name = "egovItmanLocationService")
	EgovItmanLocationService egovItmanLocationService;
	
	@Resource(name = "egovItmanSupplierService")
	EgovItmanSupplierService egovItmanSupplierService;
	
	@RequestMapping("ingroup/assetList.do")
	public String assetList(
			EgovItmanGroupVO egovItmanGroupVO, 
			@RequestParam("groIdx") String groIdx,
			HttpSession session,
			Model model) {
		
		List<EgovItmanAssetVO> assetList = egovItmanAssetService.selectAssetList(egovItmanGroupVO);
		model.addAttribute("assetList", assetList);
		
		egovItmanGroupVO.setGroOwnerIdx(groIdx);
		String groupImage = egovItmanGroupService.selectGroupImage(egovItmanGroupVO);
		model.addAttribute("groupImage", groupImage);
		
		String memIdx = (String) session.getAttribute("memIdx");
		EgovItmanMemberVO egovItmanMemberVO = new EgovItmanMemberVO();
		egovItmanMemberVO.setMemIdx(memIdx);
		List<EgovItmanGroupVO> groupList = egovItmanGroupService.selectGroupList(egovItmanMemberVO);
		model.addAttribute("groupList", groupList);
		
		model.addAttribute("groIdx", groIdx);
		
		return "itman/ingroup/assetList";
	}
	
	@RequestMapping("ingroup/assetWrite.do")
	public String assetsWrite(Model model, @RequestParam("groIdx") String groIdx) {
		
		EgovItmanGroupVO egovItmanGroupVO = new EgovItmanGroupVO();
		egovItmanGroupVO.setGroIdx(groIdx);
		model.addAttribute("groIdx", groIdx);
		
		List<EgovItmanAssetCategoryVO> assetCategoryList = egovItmanAssetCategoryService.selectAssetCategoryList(egovItmanGroupVO);
		model.addAttribute("assetCategoryList", assetCategoryList);
		
		List<EgovItmanStateVO> stateList = egovItmanStateService.selectStateList(egovItmanGroupVO);
		model.addAttribute("stateList", stateList);
		
		List<EgovItmanLocationVO> locationList = egovItmanLocationService.selectLocationList(egovItmanGroupVO);
		model.addAttribute("locationList", locationList);
		
		List<EgovItmanSupplierVO> supplierList = egovItmanSupplierService.selectSupplierList(egovItmanGroupVO);
		model.addAttribute("supplierList", supplierList);
		
		return "itman/ingroup/assetWrite";
	}
	
	@RequestMapping("ingroup/igProcess/assetWriteProc.do")
	public String assetWriteProc(
			@RequestParam("file") MultipartFile file,
			EgovItmanAssetVO egovItmanAssetVO
			) {
		
		if (!file.isEmpty()) {
			// 이미지 업로드 경로: C:\eGovFrameDev-4.3.1-64bit\workspace-egov\.metadata\.plugins\org.eclipse.wst.server.core\tmp0\wtpwebapps\DRINK\upload\asset
			String uploadPath = request.getServletContext().getRealPath("/upload/asset");
	        File uploadDir = new File(uploadPath);
	        if (!uploadDir.exists()) uploadDir.mkdirs();

	        String originalFilename = file.getOriginalFilename();
	        String savedFileName = UUID.randomUUID().toString() + "_" + originalFilename;
	        File target = new File(uploadPath, savedFileName);
	        file.transferTo(target);

	        egovItmanGroupVO.setGroImg(savedFileName); // DB에는 파일명만 저장
	    }
		
		return "";
	}
}
