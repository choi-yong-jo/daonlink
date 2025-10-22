package com.daon.pjt.core.constant;

/**
 * ResultCode.java
 * [공통] API 응답 코드 상수 설정
 * Message 문구는 DB or Message properties 에서 문구 가져옴
 * @author 김윤섭
 * @since 2025-07-22
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-22	김윤섭		    E9998 코드 추가
 * </pre>
 */
public class ResultCode {

    public static final String OK = "0000";
    public static final String OK_MSG = "정상 처리 되었습니다.";

    public static final String E9999 = "9999";
    public static final String E9999_MSG = "시스템 오류가 발생하였습니다.";

    public static final String E9100= "E9100";
    public static final String E9100_MSG = "{0} 값이 없습니다.";

    public static final String E9105= "E9105";
    public static final String E9105_MSG = "{0} 을(를) 확인해주세요.";

    public static final String E9106= "E9106";
    public static final String E9106_MSG = "중복된 {0} 값이 존재합니다.";

    public static final String E9104= "E9104";
    public static final String E9104_MSG = "중복된 값이 존재합니다.";

    public static final String E9107= "E9107";
    public static final String E9107_MSG = "필수값이 없습니다.";

    /** Login  관련 Error Code */
    public static final String E9101= "E9101";
    public static final String E9101_MSG = "등록되지 않은 사용자 입니다.";

    public static final String E9102= "E9102";
    public static final String E9102_MSG = "로그인 정보가 잘못되었습니다.";

    public static final String E9103= "E9103";
    public static final String E9103_MSG = "자격 증명에 실패하였습니다.";

    /** Login  관련 Error Code End */

    /** LNB 메뉴 목록 조회 관련 Error Code */
    public static final String E9151= "E9151";
    public static final String E9151_MSG= "관리자 권한 설정 정보가 없습니다.";

    public static final String E9152 = "E9152";
    public static final String E9152_MSG = "메뉴 고유ID 정보가 없습니다.";
    /** LNB 메뉴 목록 조회 관련 Error Code */



    /** Login  Jwt Token 관련 Error Code */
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

    /** Login  Jwt Token 관련 Error Code End */

    public static final String E9998 = "E9998";
    public static final String E9998_MSG = "Message Code 정보가 없습니다.";

}
