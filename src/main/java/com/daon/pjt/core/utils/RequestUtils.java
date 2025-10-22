package com.daon.pjt.core.utils;

import com.daon.pjt.biz.common.jwt.BizJwtToken;
import com.daon.pjt.biz.common.jwt.dto.BizJwtTokenDTO;
import com.daon.pjt.biz.common.jwt.impl.BizJwtTokenImpl;
import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.config.security.constant.SecurityConst;
import com.daon.pjt.core.constant.BROWSER_TYPE;
import jakarta.servlet.http.HttpServletRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * HttpServletRequest 관련 Utils
 *
 * @Date 2025-07-31
 */
public class RequestUtils {

    /**
     * client Ip 주소 가져오기
     *
     * @param request
     * @return
     * @throws UnknownHostException
     */
    public static String getClientIp(HttpServletRequest request) throws UnknownHostException {
        String ip = request.getHeader("x-forwarded-for");
        if (isClientIp(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (isClientIp(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (isClientIp(ip)) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (isClientIp(ip)) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (isClientIp(ip)) {
            ip = request.getRemoteAddr();
        }
        if (isLocalClientIp(ip)) {
            ip = InetAddress.getLocalHost().getHostAddress();
        }
        return ip;
    }

    /**
     * HttpHeader User-Agent 값 가져오기
     *
     * @param request
     * @return
     */
    public static String getUserAgent(HttpServletRequest request) {
        return request.getHeader("user-agent");
    }

    /**
     * 클라이언트 접속 브라우져 정보 가져오기
     *
     * @param request
     * @return
     */
    public static String getBrowser(HttpServletRequest request) {
        String sUserAgent = getUserAgent(request);
        String sBrowser = "";
        if (sUserAgent != null) {
            if (sUserAgent.contains("MSIE") || sUserAgent.contains("Trident")) {
                sBrowser = BROWSER_TYPE.IE;
            } else if (sUserAgent.contains("Firefox")) {
                sBrowser = BROWSER_TYPE.FIRE_FOX;
            } else if (sUserAgent.contains("Chrome")) {
                sBrowser = BROWSER_TYPE.CHROME;
            } else if (sUserAgent.contains("Safari")) {
                sBrowser = BROWSER_TYPE.SAFARI;
            } else if (sUserAgent.contains("Opera")) {
                sBrowser = BROWSER_TYPE.OPERA;
            }
        }
        return sBrowser;
    }

    /**
     * ip 값 존재 여부
     *
     * @param ip
     * @return true/false
     */
    public static boolean isClientIp(String ip) {
        return StringUtils.isNull(ip) || "unknown".equalsIgnoreCase(ip);
    }

    /**
     * local ip 값 존재 여부
     *
     * @param ip
     * @return true/false
     */
    public static boolean isLocalClientIp(String ip) {
        return ip.equals("0:0:0:0:0:0:0:1") || ip.equals("127.0.0.1");
    }


    /**
     * HttpServletRequest Header 정보 및 Token Payload 정보 취득 셋팅
     *
     * @param request
     * @return
     * @throws Exception
     */
    public static ApiHeaderDTO setRequestHeaderData(HttpServletRequest request) throws Exception {
        BizJwtToken cBizJwtToken = new BizJwtTokenImpl();
        BizJwtTokenDTO cBizJwtTokenDTO = cBizJwtToken.getRefreshTokenHeader(request);

        String sUserAgent = RequestUtils.getUserAgent(request);
        String sClientIp = RequestUtils.getClientIp(request);

        String sAuthorization = request.getHeader(SecurityConst.AUTHORIZATION);
        String sToken = JwtUtils.reserveToken(request);

        return ApiHeaderDTO.builder()
                .hdrAccessToken(sAuthorization)
                .hdrClientIp(sClientIp)
                .hdrUserAgent(sUserAgent)
                .hdrAccessToken(sToken)
                .hdrAdminUuid(cBizJwtTokenDTO.getAdminUuid())
                .hdrAdminLoginId(cBizJwtTokenDTO.getAdminLoginId())
                .hdrAdminNm(cBizJwtTokenDTO.getAdminNm())
                .build();
    }

    /**
     * HttpServletRequest Header 정보 및 Token Payload 정보
     *
     * @param request
     * @return
     * @throws Exception
     */
    public static ApiHeaderDTO getRequestHeaderData(HttpServletRequest request) throws Exception {
        return (ApiHeaderDTO) request.getAttribute("apiHeaderDTO");
    }

    /**
     * 현재 로그인 된 사용자 UUID 조회
     * - HttpServletRequest Header 정보 및 Token Payload 정보에서 추출
     *
     * @param request
     * @return
     * @throws Exception
     */
    public static String getAdminUuidFromRequestHeader(HttpServletRequest request) throws Exception {
        return getRequestHeaderData(request)
                .getHdrAdminUuid();
    }
}
