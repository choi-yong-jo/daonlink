package com.daon.pjt.biz.common.jwt.impl;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.jwt.BizJwtToken;
import com.daon.pjt.biz.common.jwt.dto.BizJwtTokenDTO;
import com.daon.pjt.core.constant.ADMIN_ROLE;
import com.daon.pjt.core.config.security.constant.SecurityConst;
import com.daon.pjt.core.constant.DATE_FORMAT;
import com.daon.pjt.core.utils.CookieUtils;
import com.daon.pjt.core.utils.DateUtils;
import com.daon.pjt.core.utils.JwtUtils;
import com.daon.pjt.core.utils.StringUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.http.HttpServletRequest;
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
        pJwtMap.put("adminUuid",  cBizAdminDTO.getAdminUuid() );      // 사용자 유일키
        pJwtMap.put("adminLoginId", cBizAdminDTO.getAdminLoginId()  );  // 아이디
        pJwtMap.put("adminNm", cBizAdminDTO.getAdminNm() );        // 이름
        pJwtMap.put("role", ADMIN_ROLE.ADMIN);

        /** access token 생성 */
        return JwtUtils.getAccessToken( cBizAdminDTO.getAdminLoginId(), pJwtMap);
    }

    /**
     * jwt access token 생성
     * @date 2025-08-01
     * @param adminUuid
     * @param adminLoginId
     * @param adminNm
     * @return
     * @throws Exception
     */
    @Override
    public String createAccessToken(String adminUuid, String adminLoginId, String adminNm) throws Exception {

        BizAdminDTO cBizAdminDTO = BizAdminDTO.builder()
                .adminLoginId(adminLoginId)
                .adminUuid(adminUuid)
                .adminNm(adminNm)
                .build();

        /** access token 생성 */
        return this.createAccessToken(cBizAdminDTO);
    }

    /**
     * Http Header 에 있는 JWT RefreshToken 정보 조회 하기
     * @date   2025-08-01
     * @param request
     * @return
     * @throws Exception
     */
    @Override
    public BizJwtTokenDTO getRefreshTokenHeader(HttpServletRequest request) throws Exception {
        String sOperation = LogUtils.getOperation(BizJwtTokenImpl.class, "getRefreshTokenHeader");

        BizJwtTokenDTO cBizJwtTokenDTO = new BizJwtTokenDTO();

        // 쿠키에서 Refresh Token 가져오기
        String sToken = CookieUtils.getCookieValue(request, SecurityConst.REFRESH_TOKEN_HEADER);
        log.info(sOperation+"sToken :{}", sToken);
        if (sToken != null) {

            // 정상 토큰 여부 확인
            if(  !JwtUtils.validateJwtToken( sToken ) ){
                return cBizJwtTokenDTO;
            }

            // JWT로부터 사용자 정보 추출
            Map<String, Object> adminInfo = JwtUtils.getJwtTokenClaim(sToken);
            log.info(sOperation + "getRefreshTokenHeadern {}", adminInfo);

            String adminUuid = StringUtils.toStr( adminInfo.get("adminUuid") );
            String adminLoginId = StringUtils.toStr( adminInfo.get("adminLoginId") );
            String adminNm = StringUtils.toStr( adminInfo.get("adminNm") );
            long exp = Long.parseLong(StringUtils.toStr( adminInfo.get("exp") ));
            long iat = Long.parseLong(StringUtils.toStr( adminInfo.get("iat") ));

            String sExpireDate = DateUtils.getDateToString(exp, DATE_FORMAT.ISO_8601_FORMAT);
            String sIssuedDate = DateUtils.getDateToString(iat, DATE_FORMAT.ISO_8601_FORMAT);

            cBizJwtTokenDTO = BizJwtTokenDTO.builder()
                    .adminUuid( adminUuid )
                    .adminLoginId(adminLoginId)
                    .adminNm(adminNm)
                    .exp(exp)
                    .iat(iat)
                    .expireDate(sExpireDate)
                    .issuedDate(sIssuedDate)
                    .build();

            log.info("getRefreshTokenHeadern cBizJwtTokenDTO : {}", cBizJwtTokenDTO);

        } else {
            log.warn("RefToken is null. Unable to extract adminInfo.");
        }

        return cBizJwtTokenDTO;
    }
}
