package com.ssg.pjt.biz.common.admin.mapper;

import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizAdminAuthGrpMapper {

    /**
     * 관리자 권한 그룹 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDTO> findAdminAuthGrpList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 관리자 권한 그룹 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDtlDTO> findAdminAuthGrpDtlList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

}
