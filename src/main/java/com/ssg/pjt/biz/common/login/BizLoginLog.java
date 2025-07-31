package com.ssg.pjt.biz.common.login;

import com.ssg.pjt.biz.common.login.dto.BizLoginLogDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ReqLoginDTO;

/**
 * 로그인 이력 관리
 * @date 2025-07-31
 */
public interface BizLoginLog {

    /**
     * 로그인 이력 관리 등록 처리
     * @param sRegistId :로그인요청ID
     * @param sCode : 결과 코드
     * @param sMsg  : 결과 메시지
     * @param cReqLoginDTO : 로그인 요청 DTO
     * @throws Exception
     */
    void saveLoginLog(String sRegistId, String sCode, String sMsg, ReqLoginDTO cReqLoginDTO) throws Exception;
}
