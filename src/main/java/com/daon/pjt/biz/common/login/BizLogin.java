package com.daon.pjt.biz.common.login;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.platform.api.bo.common.login.dto.req.ReqLoginDTO;

public interface BizLogin {

    /**
     * 로그인 사용자 유효성 및 인증/인가 체크
     * @param cReqLoginDTO
     * @return BizAdminDTO
     * @throws Exception
     */
    BizAdminDTO loginUserAuthenticationCheck(ReqLoginDTO cReqLoginDTO) throws Exception;

}
