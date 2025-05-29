package com.ssg.pjt.bo.login.service.impl;

import com.ssg.pjt.bo.login.service.LoginService;
import com.ssg.pjt.core.utils.JwtUtils;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class LoginServiceImpl implements LoginService {


/*
    private final BizMember cBizMember;
*/

    /**
     * 로그인 처리
     */
    @Override
    public Map<String, Object> loginProcess(HttpServletResponse response, Map<String, Object> pMap) {

        /** 로그인 처리 */
//        Map<String, Object> memberMap = cBizMember.getMemberInfo(pMap);
//
//        /** 사용자 정보 없을 경우 */
//        if( StringUtils.isNull( memberMap ) )
//            throw new ValidationCheckException( ResultCode.E9100, "사용자 정보가 없습니다.");

//        String loginId = StringUtils.nullToBlank( memberMap.get("loginId") );
//        String passwd = StringUtils.nullToBlank( memberMap.get("passwd") );
//
//
//        String refToken = StringUtils.nullToBlank( memberMap.get("REF_TOKEN") );
//        String mbbrNo = StringUtils.nullToBlank( memberMap.get("MBBR_NO") );
        String mbbrNo = "61546546";
        String loginId = "61546546";
        String passwd = "61546546";

//        log.info("loginProcess loginId:{}", new UsernamePasswordAuthenticationToken( loginId, passwd ));
//        Authentication cAuthentication = authenticationManager.authenticate( new UsernamePasswordAuthenticationToken( loginId, passwd ) );
//        SecurityContextHolder.getContext().setAuthentication( cAuthentication );
//        log.info("loginProcess cAuthentication :{}", cAuthentication );

        String refToken = "";
//        if( "".equals( refToken ) )
//        {
        String tokenUniqId = UUID.randomUUID().toString();
        Map<String, Object> jwtRefMap = new HashMap<String, Object>();
        jwtRefMap.put("mbbrNo", mbbrNo);
        jwtRefMap.put("tokenId", tokenUniqId);
        jwtRefMap.put("auth", "1");
        jwtRefMap.put("role", "ADMIN");

        /** refresh token 생성 */
        refToken = JwtUtils.getRefreshToken( mbbrNo, jwtRefMap );

        ResponseCookie cookie = ResponseCookie.from("RefToken", refToken)
                .maxAge(60*60*24*30)
                .secure(true)
                .httpOnly(true)
                .sameSite("None")
                .path("/")
                .domain("localhost")
                .build();
        response.setHeader("Set-Cookie", cookie.toString());
//        }

        Map<String, Object> jwtAccMap = new HashMap<String, Object>();
        jwtAccMap.put("mbbrNo", mbbrNo);
        jwtAccMap.put("auth", "1");
        jwtAccMap.put("role", "ADMIN");

        /** access token 생성 */
        String accessToken = JwtUtils.getAccessToken(mbbrNo, jwtAccMap );

        Map<String, Object> rsMap = new HashMap<String, Object>();
        rsMap.put("accessToken", accessToken);

        return rsMap;
    }

}
