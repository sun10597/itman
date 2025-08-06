package egovframework.itman.employee.service;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.mapper.Mapper;

import egovframework.itman.employee.service.EgovItmanGroupVO;

@Mapper("egovItmanGroupMapper") 
public interface EgovItmanGroupMapper {

    /** 목록 조회 */
    List<EgovItmanGroupVO> selectEmployeeList(EgovItmanGroupVO searchVO) throws Exception;

    /** 전체 개수 조회 */
    int selectEmployeeListTotCnt(EgovItmanGroupVO searchVO) throws Exception;
    
    /** 그룹 등록 */
    void insertGroup(EgovItmanGroupVO groupVO) throws Exception;

}