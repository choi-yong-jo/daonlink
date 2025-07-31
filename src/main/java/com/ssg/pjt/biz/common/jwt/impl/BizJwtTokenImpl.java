package com.ssg.pjt.biz.common.jwt.impl;

import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.jwt.BizJwtToken;
import com.ssg.pjt.core.config.api.constant.ADMIN_ROLE;
import com.ssg.pjt.core.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * JWT Token 관련
 * @Date 2025-07-31
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BizJwtTokenImpl implements BizJwtToken {

    @Override
    public String createRefreshToken(BizAdminDTO cBizAdminDTO, long lExpireTime) throws Exception {
        Map<String, Object> pJwtMap = new HashMap<>();
        String tokenUniqId = UUID.randomUUID().toString();

        pJwtMap.put("tokenId", tokenUniqId);   // 토큰KEY
        pJwtMap.put("adminUuid",  cBizAdminDTO.getAdminUuid() );      // 사용자 유일키
        pJwtMap.put("adminLoginId", cBizAdminDTO.getAdminLoginId()  );  // 아이디
        pJwtMap.put("adminNm", cBizAdminDTO.getAdminNm() );        // 이름
        pJwtMap.put("role", ADMIN_ROLE.ADMIN);       // 권한

        /** refresh token 생성 */
        return JwtUtils.getRefreshToken( cBizAdminDTO.getAdminLoginId(), pJwtMap, lExpireTime);
    }

    /**
     * jwt refresh token 생성
     * @date    2025-07-31
     * @return
     * @throws Exception
     */
    @Override
    public String createRefreshToken(BizAdminDTO cBizAdminDTO) throws Exception {

        Map<String, Object> pJwtMap = new HashMap<>();
        String tokenUniqId = UUID.randomUUID().toString();

        pJwtMap.put("tokenId", tokenUniqId);   // 토큰KEY
        pJwtMap.put("adminUuid",  cBizAdminDTO.getAdminUuid() );      // 사용자 유일키
        pJwtMap.put("adminLoginId", cBizAdminDTO.getAdminLoginId()  );  // 아이디
        pJwtMap.put("adminNm", cBizAdminDTO.getAdminNm() );        // 이름
        pJwtMap.put("role", ADMIN_ROLE.ADMIN);       // 권한

        /** refresh token 생성 */
        return JwtUtils.getRefreshToken( cBizAdminDTO.getAdminLoginId(), pJwtMap);
    }
    /**
     * jwt access token 생성
     * @date    2025-07-31
     * @return
     * @throws Exception
     */
    @Override
    public String createAccessToken(BizAdminDTO cBizAdminDTO, long lExpireTime) throws Exception {
        Map<String, Object> pJwtMap = new HashMap<>();
        pJwtMap.put("auth", "1");
        pJwtMap.put("adminUuid",  cBizAdminDTO.getAdminUuid() );      // 사용자 유일키
        pJwtMap.put("adminLoginId", cBizAdminDTO.getAdminLoginId()  );  // 아이디
        pJwtMap.put("adminNm", cBizAdminDTO.getAdminNm() );        // 이름
        pJwtMap.put("role", ADMIN_ROLE.ADMIN);

        /** access token 생성 */
        return JwtUtils.getAccessToken( cBizAdminDTO.getAdminLoginId(), pJwtMap, lExpireTime);
    }

    /**
     * jwt access token 생성
     * @date    2025-07-31
     * @return
     * @throws Exception
     */
    @Override
    public String createAccessToken(BizAdminDTO cBizAdminDTO) throws Exception {
        Map<String, Object> pJwtMap = new HashMap<>();
        pJwtMap.put("auth", "1");
        pJwtMap.put("adminUuid",  cBizAdminDTO.getAdminUuid() );      // 사용자 유일키
        pJwtMap.put("adminLoginId", cBizAdminDTO.getAdminLoginId()  );  // 아이디
        pJwtMap.put("adminNm", cBizAdminDTO.getAdminNm() );        // 이름
        pJwtMap.put("role", ADMIN_ROLE.ADMIN);

        /** access token 생성 */
        return JwtUtils.getAccessToken( cBizAdminDTO.getAdminLoginId(), pJwtMap);
    }
}
