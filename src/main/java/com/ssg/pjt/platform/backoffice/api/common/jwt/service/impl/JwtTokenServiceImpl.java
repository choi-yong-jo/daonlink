package com.ssg.pjt.platform.backoffice.api.common.jwt.service.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.jwt.BizJwtToken;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.LoginException;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.common.jwt.service.JwtTokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
/**
 * JwtTokenServiceImpl.java
 * JWT Token 생성 service Impl
 *
 * @author 김윤섭
 * @since 2025-08-01
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-01	김윤섭				최초 작성
 * </pre>
 */
@Slf4j
@Service(value = "BackofficeJwtTokenServiceImpl")
@RequiredArgsConstructor
public class JwtTokenServiceImpl implements JwtTokenService {

    private final BizJwtToken bizJwtToken;

    private final BizAdmin bizAdmin;

    @Override
    public String createAccessToken( String sAdminUUID ) throws Exception {
        // 관리자 고유ID 값 확인
        if(StringUtils.isNull(sAdminUUID)){
            throw new ValidationCheckException( ResultCode.E9101 );
        }
        // 관리자 고유ID로 관리자 정보 조회
        BizAdminDTO rsBizAdminDTO =  bizAdmin.findOneByAdminMstUUID(sAdminUUID);

        // 관리자 정보 없을 경우
        if ( rsBizAdminDTO == null ) {
            throw new ValidationCheckException( ResultCode.E9101 );
        }

       return bizJwtToken.createAccessToken( rsBizAdminDTO );
    }
}
