package com.ssg.pjt.platform.backoffice.api.system.adminAuth.service;

import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthAdminListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.req.ReqAdminAuthMenuMappingListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res.*;

public interface AdminAuthService {

    /**
     * 시스템 관리 > 관리자 관리
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 목록 조회
     * @date 2025-08-19
     * @param reqAdminAuthGrpListDTO
     * @return
     * @throws Exception
     */
    ResAdminAuthGrpListDTO getAdminAuthGrpList(ReqAdminAuthGrpListDTO reqAdminAuthGrpListDTO)throws Exception;


    /**
     * 시스템 관리 > 관리자 관리
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 상세 목록 조회
     * @date 2025-08-19
     * @return
     * @throws Exception
     */
    ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(ReqAdminAuthGrpDtlListDTO pReqAdminAuthGrpDtlListDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 권한 관리 > 권한 메뉴 목록 조회
     * 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    ResAdminAuthMenuMappingListDTO getAuthMenuMappingList(ReqAdminAuthMenuMappingListDTO pReqAdminAuthMenuMappingListDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 권한 관리 > 관리자 목록 조회
     * 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    ResAdminAuthAdminListDTO getAdminAuthAdminList(ReqAdminAuthAdminListDTO pReqAdminAuthAdminListDTO) throws Exception;


    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @param pRegistId
     * @param pReqSaveAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    ResSaveAdminAuthGrpDTO saveAdminAuthGrp( String pRegistId, ReqSaveAdminAuthGrpDTO pReqSaveAdminAuthGrpDTO) throws Exception;
    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @param pRegistId
     * @param pReqSaveAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    ResSaveAdminAuthGrpDtlDTO saveAdminAuthGrpDtl( String pRegistId, ReqSaveAdminAuthGrpDtlDTO pReqSaveAdminAuthGrpDtlDTO ) throws Exception;

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 메뉴 매핑 저장 처리
     * @param pRegistId
     * @param pReqSaveAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    ResAdminAuthMenuMappingSaveDTO saveAdminAuthMenuMapping(String pRegistId, ReqSaveAuthMenuMappingDTO pReqSaveAuthMenuMappingDTO ) throws Exception;



    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 삭제 처리
     * @param pRegistId
     * @param pReqRemoveAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    ResRemoveAdminAuthGrpDTO removeAdminAuthGrpMst(String pRegistId, ReqRemoveAdminAuthGrpDTO pReqRemoveAdminAuthGrpDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 삭제 처리
     * @param pRegistId
     * @param pReqRemoveAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    ResRemoveAdminAuthGrpDtlDTO removeAdminAuthGrpDtl( String pRegistId, ReqRemoveAdminAuthGrpDtlDTO pReqRemoveAdminAuthGrpDtlDTO ) throws Exception;
}
