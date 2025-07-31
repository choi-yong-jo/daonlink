package com.ssg.pjt.biz.common.login;

import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchAdminDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ResLoginDTO;

public interface BizLogin {

    /**
     * 로그인 사용자 유효성 및 인증/인가 체크
     * @param cReqLoginDTO
     * @return BizAdminDTO
     * @throws Exception
     */
    BizAdminDTO loginUserAuthenticationCheck(ReqLoginDTO cReqLoginDTO) throws Exception;

}
