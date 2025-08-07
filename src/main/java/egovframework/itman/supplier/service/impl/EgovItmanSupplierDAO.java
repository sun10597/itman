package egovframework.itman.supplier.service.impl;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import egovframework.itman.group.service.EgovItmanGroupVO;
import egovframework.itman.supplier.service.EgovItmanSupplierVO;

@Repository("egovItmanSupplierDAO")
public class EgovItmanSupplierDAO extends EgovAbstractMapper{

	public List<EgovItmanSupplierVO> selectSupplierList(EgovItmanGroupVO egovItmanGroupVO) {
		return selectList("egovItmanSupplierDAO.selectSupplierList", egovItmanGroupVO);
	}

	public int insertSupplier(EgovItmanSupplierVO egovItmanSupplierVO) {
		return insert("egovItmanSupplierDAO.insertSupplier", egovItmanSupplierVO);
	}

}
