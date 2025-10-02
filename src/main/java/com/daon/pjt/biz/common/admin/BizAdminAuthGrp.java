package com.daon.pjt.biz.common.admin;

import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthMenuMappingDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;

import java.util.List;

public interface BizAdminAuthGrp {

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDTO> findAdminAuthGroupList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 관리자 권한 상세 목록 조회
     * @param pAdminAuthGrpUuid
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(String pAdminAuthGrpUuid) throws Exception;


    /**
     * 관리자 권한 메뉴 목록 조회
     * @param pAdminAuthGrpUuid
     * @param pAdminAuthUuid
     * @param pMenuDept
     * @return
     * @throws Exception
     */
    List<BizAdminAuthMenuMappingDTO> findAdminAuthMenuMappingList(String pAdminAuthGrpUuid, String pAdminAuthUuid, int pMenuDept) throws Exception;


    /**
     * 관리자 권한 메뉴 목록 조회
     * @param pAdminAuthGrpUuid
     * @param pAdminAuthUuid
     * @param pUpperMenuUuid
     * @return
     * @throws Exception
     */
    List<BizAdminAuthMenuMappingDTO> findAdminAuthMenuMappingList(String pAdminAuthGrpUuid, String pAdminAuthUuid, String pUpperMenuUuid) throws Exception;


    /**
     * 관리자 권한 그룹 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    BizAdminAuthGrpDTO executeSaveAdminAuthGrp( String pRegistId, BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;


    /**
     * 관리자 권한 그룹 삭제 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    void executeDeleteAdminAuthGrp( String pRegistId, BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;



    /**
     * 관리자 권한 그룹 상세 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    BizAdminAuthGrpDtlDTO executeSaveAdminAuthGrpDtl( String pRegistId, BizAdminAuthGrpDtlDTO  pBizAdminAuthGrpDtlDTO) throws Exception;



    /**
     * 관리자 권한 그룹 상세 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    void executeDeleteAdminAuthGrpDtl( String pRegistId, BizAdminAuthGrpDtlDTO  pBizAdminAuthGrpDtlDTO) throws Exception;

    /**
     * 관리자 권한 그룹 상세 삭제 처리
     * @param pRegistId
     * @param pAdminAuthGrpUuid
     * @return
     * @throws Exception
     */
    void removeAdminAuthGrpDtlByAdminAuthGrpUuid( String pRegistId, String pAdminAuthGrpUuid) throws Exception;


    /**
     * 관리자 권한 그룹 메뉴 매핑 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    BizAdminAuthMenuMappingDTO executeSaveAdminAuthMenuMapping(  String pRegistId, BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO ) throws  Exception;


    /**
     * 관리자 권한 그룹 메뉴 매핑 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    BizAdminAuthMenuMappingDTO executeRemoveAdminAuthMenuMapping(  String pRegistId, BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO ) throws  Exception;


}
