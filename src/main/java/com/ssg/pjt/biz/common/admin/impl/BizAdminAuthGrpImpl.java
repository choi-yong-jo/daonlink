package com.ssg.pjt.biz.common.admin.impl;

import com.ssg.pjt.biz.common.admin.BizAdminAuthGrp;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.ssg.pjt.biz.common.admin.mapper.BizAdminAuthGrpMapper;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizAdminAuthGrpImpl implements BizAdminAuthGrp {

    private final BizAdminAuthGrpMapper cBizAdminAuthGrpMapper;

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDTO> findAdminAuthGroupList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception {
        return cBizAdminAuthGrpMapper.findAdminAuthGrpList(pSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception {
        return cBizAdminAuthGrpMapper.findAdminAuthGrpDtlList(pSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 상세 목록 조회
     * @param pAdminAuthGrpUuid : 관리자 권한 그룹 고유 ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(String pAdminAuthGrpUuid) throws Exception {

        if ( StringUtils.isNull(pAdminAuthGrpUuid) ) {
            throw new ValidationCheckException(ResultCode.E9100, "관리자 권한 그룹 고유ID값이 없습니다.");
        }

        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpUuid( pAdminAuthGrpUuid )
                .build();

        return this.findAdminAuthGroupDetailList( srchBizAdminDTO );
    }
}
