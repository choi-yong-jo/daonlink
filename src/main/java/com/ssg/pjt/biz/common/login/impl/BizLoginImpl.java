package com.ssg.pjt.biz.common.login.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.login.BizLogin;
import com.ssg.pjt.biz.common.login.BizLoginLog;
import com.ssg.pjt.biz.common.login.dto.BizLoginLogDTO;
import com.ssg.pjt.core.config.api.constant.ADMIN_ROLE;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.LoginException;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.JwtUtils;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ResLoginDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizLoginImpl implements BizLogin {

    private final BizAdmin cBizAdmin;

    private final AuthenticationManager authenticationManager;

    private final PasswordEncoder passwordEncoder;

    private final BizLoginLog cBizLoginLog;

    /**
     * 로그인 사용자 유효성 및 인증/인가 체크
     * @param reqLoginDTO
     * @return BizAdminDTO
     * @throws Exception
     */
    @Override
    public BizAdminDTO loginUserAuthenticationCheck(ReqLoginDTO reqLoginDTO) throws Exception {

        // 관리자 정보 조회
        BizAdminDTO rsBizAdminDTO = cBizAdmin.findOneByLoginId( reqLoginDTO.getLoginId() );

        // 관리자 정보 없을 경우
        if ( rsBizAdminDTO == null ) {
            throw new LoginException( ResultCode.E9101 ,"", reqLoginDTO);
        }

        // 입력된 비밀번호와 등록된 비밀번호가 다른지 확인
        boolean loginFlag = passwordEncoder.matches( reqLoginDTO.getLoginPw(), rsBizAdminDTO.getAdminPw() );

        if( !loginFlag )
        {
            throw new LoginException( ResultCode.E9102,"", reqLoginDTO);
        }

        try {
            Authentication cAuthentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken( rsBizAdminDTO.getAdminLoginId(), reqLoginDTO.getLoginPw() ) );
            SecurityContextHolder.getContext().setAuthentication(cAuthentication);
        } catch (Exception e) {
            log.error("로그인 실패: {}", e.getMessage());  // 전체 스택트레이스 출력
            throw new LoginException( ResultCode.E9103, "", reqLoginDTO );
        }

        return rsBizAdminDTO;
    }


}
