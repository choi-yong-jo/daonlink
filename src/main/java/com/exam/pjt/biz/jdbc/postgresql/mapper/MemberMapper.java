package com.exam.pjt.biz.jdbc.postgresql.mapper;

import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
/**
 * 회원 관련
 * @author joys
 *
 */
@Mapper
public interface MemberMapper {
    /**
    * 회원 정보 조회
    *
    * @param pMap
    * @return
    */
    public Map<String, Object> selectMemberInfo( Map<String, Object> pMap);

    /**
     * Refresh Token 정보 UPDATE
     * @param pMap
     */
    public void updateMemberRefToken( Map<String, Object> pMap);

}
