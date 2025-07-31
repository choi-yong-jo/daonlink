package com.ssg.pjt.core.utils;

import com.ssg.pjt.core.config.api.constant.BROWSER_TYPE;
import jakarta.servlet.http.HttpServletRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * HttpServletRequest 관련 Utils
 * @Date 2025-07-31
 */
public class RequestUtils {

    /**
     * client Ip 주소 가져오기
     * @param request
     * @return
     * @throws UnknownHostException
     */
    public static String getClientIp(HttpServletRequest request) throws UnknownHostException {
        String ip = request.getHeader("x-forwarded-for");
        if ( isClientIp( ip ) ) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (isClientIp( ip )) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (isClientIp( ip )) {
            ip = request.getHeader("HTTP_CLIENT_IP");
        }
        if (isClientIp( ip )) {
            ip = request.getHeader("HTTP_X_FORWARDED_FOR");
        }
        if (isClientIp( ip )) {
            ip = request.getRemoteAddr();
        }
        if ( isLocalClientIp( ip ) ) {
            ip = InetAddress.getLocalHost().getHostAddress();
        }
        return ip;
    }

    /**
     * HttpHeader User-Agent 값 가져오기
     * @param request
     * @return
     */
    public static String getUserAgent(HttpServletRequest request) {
        return request.getHeader("user-agent");
    }

    /**
     * 클라이언트 접속 브라우져 정보 가져오기
     * @param request
     * @return
     */
    public static String getBrowser(HttpServletRequest request) {
        String sUserAgent = getUserAgent(request);
        String sBrowser = "";
        if (sUserAgent != null) {
            if( sUserAgent.contains("MSIE") || sUserAgent.contains("Trident"))
            {
                sBrowser = BROWSER_TYPE.IE;
            } else if( sUserAgent.contains("Firefox") ){
                sBrowser = BROWSER_TYPE.FIRE_FOX;
            } else if( sUserAgent.contains("Chrome") ){
                sBrowser = BROWSER_TYPE.CHROME;
            } else if( sUserAgent.contains("Safari") ){
                sBrowser = BROWSER_TYPE.SAFARI;
            } else if( sUserAgent.contains("Opera") ){
                sBrowser = BROWSER_TYPE.OPERA;
            }
        }
        return sBrowser;
    }

    /**
     * ip 값 존재 여부
     * @param ip
     * @return true/false
     */
    public static boolean isClientIp(String ip) {
        return StringUtils.isNull(ip) || "unknown".equalsIgnoreCase(ip);
    }
    /**
     * local ip 값 존재 여부
     * @param ip
     * @return true/false
     */
    public static boolean isLocalClientIp(String ip) {
        return ip.equals("0:0:0:0:0:0:0:1") || ip.equals("127.0.0.1");
    }
    
}
