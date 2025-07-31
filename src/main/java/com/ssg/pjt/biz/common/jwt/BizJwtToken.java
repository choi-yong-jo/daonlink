package com.ssg.pjt.biz.common.jwt;

import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.core.utils.constant.ExpireTime;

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
}
