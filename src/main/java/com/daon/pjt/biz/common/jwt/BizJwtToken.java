package com.daon.pjt.biz.common.jwt;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.jwt.dto.BizJwtTokenDTO;
import jakarta.servlet.http.HttpServletRequest;

/**
 * JWT Token 관련
 * @date 2025-07-31
 */
public interface BizJwtToken {
    /**
     * jwt refresh token 생성
     * @date    2025-07-31
     * @param cBizAdminDTO
     * @param lExpireTime
     * @return
     * @throws Exception
     */
    String createRefreshToken(BizAdminDTO cBizAdminDTO, long lExpireTime) throws Exception;

    /**
     * jwt refresh token 생성
     * @date    2025-07-31
     * @param cBizAdminDTO
     * @return
     * @throws Exception
     */
    String createRefreshToken(BizAdminDTO cBizAdminDTO) throws Exception;

    /**
     * jwt access token 생성
     * @date    2025-07-31
     * @param cBizAdminDTO
     * @param lExpireTime
     * @return
     * @throws Exception
     */
    String createAccessToken(BizAdminDTO cBizAdminDTO, long lExpireTime) throws Exception;

    /**
     * jwt access token 생성
     * @date    2025-07-31
     * @param cBizAdminDTO
     * @return
     * @throws Exception
     */
    String createAccessToken(BizAdminDTO cBizAdminDTO) throws Exception;

    /**
     * jwt access token 생성
     * @date 2025-08-01
     * @param adminUuid
     * @param adminLoginId
     * @param adminNm
     * @return
     * @throws Exception
     */
    String createAccessToken(String adminUuid, String adminLoginId, String adminNm) throws Exception;

    /**
     * Http Header 에 있는 JWT RefreshToken 정보 조회 하기
     * @date   2025-08-01
     * @param request
     * @return
     * @throws Exception
     */
    BizJwtTokenDTO getRefreshTokenHeader( HttpServletRequest request ) throws Exception;

}
