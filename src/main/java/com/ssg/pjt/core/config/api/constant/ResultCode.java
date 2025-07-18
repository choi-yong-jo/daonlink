package com.ssg.pjt.core.config.api.constant;

/**
 * @create 2024.10.17
 * @description Api Result Code Contant
 * @history
 * 2024.10.17 | kys |
 */
public class ResultCode {

    public static final String OK = "0000";
    public static final String OK_MSG = "정상 처리 되었습니다.";

    public static final String E9999 = "9999";
    public static final String E9999_MSG = "시스템 오류가 발생하였습니다.";

    public static final String E9100= "E9100";
    public static final String E9100_MSG = "필수값이 없습니다.";


    public static final String E9001= "E9001";
    public static final String E9001_MSG = "유효하지 않는 토큰입니다.";

    public static final String E9002= "E9002";
    public static final String E9002_MSG = "토큰 유효 기간이 만료되었습니다.";

    public static final String E9003= "E9003";
    public static final String E9003_MSG = "지원되지 않는 토큰입니다.";

    public static final String E9004= "E9004";
    public static final String E9004_MSG = "잘못된 토큰 정보입니다.";

    public static final String E9005= "E9005";
    public static final String E9005_MSG = "권한 정보가 없는 토큰입니다.";
}
