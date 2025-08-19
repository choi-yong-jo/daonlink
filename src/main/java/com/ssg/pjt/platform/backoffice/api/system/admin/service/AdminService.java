package com.ssg.pjt.platform.backoffice.api.system.admin.service;

import com.ssg.pjt.platform.backoffice.api.system.admin.dto.*;

public interface AdminService {

    /**
     * 시스템 관리 > 관리자 관리 > 조회
     * 관리자 목록 조회
     * @param pSrchAdminListDTO
     * @return
     * @throws Exception
     */
    ResAdminListDTO getAdminList( SrchAdminListDTO pSrchAdminListDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 목록 조회
     * @return
     * @throws Exception
     */
    ResAdminAuthGrpListDTO getAdminAuthGrpList() throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 상세 목록 조회
     * @return
     * @throws Exception
     */
    ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList( SrchAdminAuthGrpDtlDTO pSrchAdminAuthGrpDtlDTO ) throws Exception;


    /**
     * 시스템 관리 > 관리자 관리 > 관리자 상세 조회
     * @date 2025-08-18
     * @param pSrchAdminDetailDTO
     * @return
     * @throws Exception
     */
    ResAdminDetailDTO getAdminDetail( SrchAdminDetailDTO pSrchAdminDetailDTO) throws Exception;


    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정
     * @param pRegistId
     * @param pAdminDTO
     * @return
     * @throws Exception
     */
    ResAdminSaveDTO saveAdmin( String pRegistId, AdminDTO pAdminDTO ) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * @param pRegistId
     * @param pAdminRemoveDTO
     * @return
     * @throws Exception
     */
    ResAdminRemoveDTO removeAdmin( String pRegistId, AdminRemoveDTO pAdminRemoveDTO ) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 관리자 로그인ID 중복 체크
     * 관리자 로그인ID 중복 체크
     * @param pAdminCheckDTO
     * @return
     * @throws Exception
     */
    ResAdminCheckDTO getAdminLoginIdCheck( AdminCheckDTO pAdminCheckDTO) throws Exception;

}
