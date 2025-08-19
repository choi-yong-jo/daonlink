package com.ssg.pjt.biz.common.admin;

import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchBizAdminDTO;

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
}
