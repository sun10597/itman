package egovframework.itman.supplier.service;

import java.util.List;

import egovframework.itman.group.service.EgovItmanGroupVO;

public interface EgovItmanSupplierService {

	List<EgovItmanSupplierVO> selectSupplierList(EgovItmanGroupVO egovItmanGroupVO);

	int insertSupplier(EgovItmanSupplierVO egovItmanSupplierVO);

}
