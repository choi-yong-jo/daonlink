package com.daon.pjt.biz.common.login;

/**
 * 로그인 이력 관리
 * @date 2025-07-31
 */
public interface BizLoginLog {

    /**
     * 로그인 이력 관리 등록 처리
     * @param pAdminLoginId :로그인요청ID
     * @param pCode : 결과 코드
     * @param pMsg  : 결과 메시지
     * @param pClientIp : 접속 IP
     * @param pUserAgent : user-Agent
     * @throws Exception
     */
    void saveLoginLog( String pAdminLoginId, String pCode, String pMsg, String pClientIp, String pUserAgent ) throws Exception;
}
