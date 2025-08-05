package com.ssg.pjt.platform.backoffice.api.common.jwt.service;

import io.jsonwebtoken.JwtException;

/**
 * JwtTokenService.java
 * JWT Token 생성 service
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
public interface JwtTokenService {

    /**
     * AccessToken 생성
     * @param sAdminUUID
     * @return
     * @throws Exception
     */
    public String createAccessToken( String sAdminUUID ) throws Exception;
}
