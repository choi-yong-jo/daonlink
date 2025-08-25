package com.ssg.pjt.biz.common.login.impl;

import com.ssg.pjt.biz.common.login.BizLoginLog;
import com.ssg.pjt.biz.common.login.dto.BizLoginLogDTO;
import com.ssg.pjt.biz.common.login.mapper.BizLoginLogMapper;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.req.ReqLoginDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 로그인 이력 관리
 * @date 2025-07-31
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BizLoginLogImpl implements BizLoginLog {

    private final BizLoginLogMapper bizLoginLogMapper;

    /**
     * 로그인 이력 관리 등록 처리
     * @param sRegistId :로그인요청ID
     * @param sCode : 결과 코드
     * @param sMsg  : 결과 메시지
     * @param cReqLoginDTO : 로그인 요청 DTO
     * @throws Exception
     */
    @Override
    public void saveLoginLog(String sRegistId, String sCode, String sMsg, ReqLoginDTO cReqLoginDTO) throws Exception {
        /** 로그인 이력 관리 등록 - 정상 처리 */
        BizLoginLogDTO cBizLoginLogDTO = BizLoginLogDTO.builder()
                .adminLoginId( cReqLoginDTO.getLoginId() )
                .clientIp( cReqLoginDTO.getClientIp() )
                .userAgent( cReqLoginDTO.getUserAgent() )
                .rsltCd( sCode )
                .rsltMsg( sMsg )
                .build();
        cBizLoginLogDTO.setRegistId( sRegistId );
        bizLoginLogMapper.insertLoginLog( cBizLoginLogDTO );
    }
}
