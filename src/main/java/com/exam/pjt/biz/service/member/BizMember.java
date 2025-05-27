package com.exam.pjt.biz.service.member;

import java.util.Map;

public interface BizMember {

    /**
    * 회원 정보 조회
    * @param mbbrNo
    * @return
    */
    public Map<String, Object> getMemberInfo( String mbbrNo );

    /**
    * 회원 정보 조회
    * @return
    */
    public Map<String, Object> getMemberInfo( Map<String, Object> pMap );

    /**
     * Refresh Token 정보 UPDATE
     * @param mbbrNo
     * @param refToken
     */
    public void setMemberRefToken( String mbbrNo, String refToken );
}
