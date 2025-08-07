package egovframework.itman.supplier.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.supplier.service.EgovItmanSupplierService;
import egovframework.itman.supplier.service.EgovItmanSupplierVO;

@Service("egovItmanSupplierService")
public class EgovItmanSupplierServiceImpl implements EgovItmanSupplierService{

	@Resource(name = "egovItmanSupplierDAO")
	EgovItmanSupplierDAO egovItmanSupplierDAO;

	@Override
	public List<EgovItmanSupplierVO> selectSupplierList(EgovItmanGroupVO egovItmanGroupVO) {
		return egovItmanSupplierDAO.selectSupplierList(egovItmanGroupVO);
	}

	@Override
	public int insertSupplier(EgovItmanSupplierVO egovItmanSupplierVO) {
		return egovItmanSupplierDAO.insertSupplier(egovItmanSupplierVO);
	}
	
}
