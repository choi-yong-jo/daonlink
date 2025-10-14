package com.daon.pjt.biz.common.login.impl;

import com.daon.pjt.biz.common.login.BizLoginLog;
import com.daon.pjt.biz.common.login.dto.BizLoginLogDTO;
import com.daon.pjt.biz.common.login.mapper.BizLoginLogMapper;
import com.daon.pjt.platform.api.bo.common.login.dto.req.ReqLoginDTO;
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
     * @param pAdminLoginId :로그인요청ID
     * @param pCode : 결과 코드
     * @param pMsg  : 결과 메시지
     * @param pClientIp : 접속 IP
     * @param pUserAgent : user-Agent
     * @throws Exception
     */
    @Override
    public void saveLoginLog(String pAdminLoginId, String pCode, String pMsg, String pClientIp, String pUserAgent ) throws Exception {
        BizLoginLogDTO cBizLoginLogDTO = BizLoginLogDTO.builder()
                .adminLoginId( pAdminLoginId )
                .userAgent( pUserAgent )
                .clientIp( pClientIp )
                .rsltCd( pCode )
                .rsltMsg( pMsg )
                .build();
        cBizLoginLogDTO.setRegistId( pAdminLoginId );
        bizLoginLogMapper.insertLoginLog( cBizLoginLogDTO );
    }
}
