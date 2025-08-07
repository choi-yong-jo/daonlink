package com.ssg.pjt.platform.backoffice.api.system.commonCode.service.impl;

import com.ssg.pjt.biz.common.commonCode.BizCommonCode;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.ResCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service(value = "BackofficeCommonCodeService")
@RequiredArgsConstructor
public class CommonCodeServiceImpl implements CommonCodeService {

    private final BizCommonCode cBizCommonCode;

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeDTO getCommonCodeList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception {

        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpId( cSrchCommonCodeDTO.getSrchCommCdGrpId() );

        if( rsBizCommonCodeMstDTO != null )
        {
            throw new ValidationCheckException(ResultCode.E9100);
        }
        cSrchCommonCodeDTO.setSrchCommCdGrpUuid( cSrchCommonCodeDTO.getSrchCommCdGrpId() );

        List<BizCommonCodeDtlDTO> rsList = cBizCommonCode.getCommonCodeList( cSrchCommonCodeDTO );

        return ResCommonCodeDTO.builder()
                .commCdDtlList( rsList )
                .build();
    }

    /**
     * 공통 코드 마스터 - 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeMstDTO> getCommonCodeMasterList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception {
        return cBizCommonCode.getCommonCodeGrpList( cSrchCommonCodeDTO );
    }
}
