package com.ssg.pjt.platform.backoffice.api.system.admin.service;

import com.ssg.pjt.platform.backoffice.api.system.admin.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.res.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res.ResAdminAuthGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res.ResAdminAuthGrpListDTO;

public interface AdminService {

    /**
     * 시스템 관리 > 관리자 관리 > 조회
     * 관리자 목록 조회
     * @param pReqAdminListDTO
     * @return
     * @throws Exception
     */
    ResAdminListDTO getAdminList(ReqAdminListDTO pReqAdminListDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 목록 조회
     * @return
     * @throws Exception
     */
    ResAdminAdminAuthGrpListDTO getAdminAuthGrpList() throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 상세 목록 조회
     * @return
     * @throws Exception
     */
    ResAdminAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(ReqAdminAdminAuthGrpDtlListDTO pReqAdminAdminAuthGrpDtlListDTO) throws Exception;


    /**
     * 시스템 관리 > 관리자 관리 > 관리자 상세 조회
     * @date 2025-08-18
     * @param pReqAdminDetailDTO
     * @return
     * @throws Exception
     */
    ResAdminDetailDTO getAdminDetail(ReqAdminDetailDTO pReqAdminDetailDTO) throws Exception;


    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정
     * @param pRegistId
     * @param pReqSaveAdminDTO
     * @return
     * @throws Exception
     */
    ResAdminSaveDTO saveAdmin(String pRegistId, ReqSaveAdminDTO pReqSaveAdminDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * @param pRegistId
     * @param pReqRemoveAdminDTO
     * @return
     * @throws Exception
     */
    ResAdminRemoveDTO removeAdmin(String pRegistId, ReqRemoveAdminDTO pReqRemoveAdminDTO) throws Exception;

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 관리자 로그인ID 중복 체크
     * 관리자 로그인ID 중복 체크
     * @param pReqAdminCheckDTO
     * @return
     * @throws Exception
     */
    ResAdminCheckDTO getAdminLoginIdCheck(ReqAdminCheckDTO pReqAdminCheckDTO) throws Exception;

}
