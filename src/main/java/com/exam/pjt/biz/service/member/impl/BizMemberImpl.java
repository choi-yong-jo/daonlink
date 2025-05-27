package com.exam.pjt.biz.service.member.impl;

import java.util.HashMap;
import java.util.Map;

import com.exam.pjt.biz.service.member.BizMember;
import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.BadRequestException;
import com.exam.pjt.core.exception.ValidationCheckException;
import org.springframework.stereotype.Service;

import com.exam.pjt.core.utils.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizMemberImpl implements BizMember {


    /**
     * 회원정보조회
     */
    @Override
    public Map<String, Object> getMemberInfo(String mbbrNo) {
        Map<String, Object> pMap = new HashMap<String, Object>();
        pMap.put( "mbbrNo", mbbrNo );
        return this.getMemberInfo( pMap );
    }

    /**
     * 회원정보조회
     */
    @Override
    public Map<String, Object> getMemberInfo(Map<String, Object> pMap) {
//        return cMemberMapper.selectMemberInfo(pMap);
        return new HashMap<>();
    }


    /**
     * Refresh Token 정보 UPDATE
     * @param mbbrNo
     * @param refToken
     */
    @Override
    public void setMemberRefToken(String mbbrNo, String refToken) {

        if( StringUtils.isNull( mbbrNo ) )
            throw new ValidationCheckException( ResultCode.E9100, "필수값 정보가 없습니다.");

        if( StringUtils.isNull( refToken ) )
            throw new ValidationCheckException( ResultCode.E9100, "필수값 정보가 없습니다.");

        Map<String, Object> pMap = new HashMap<String, Object>();
        pMap.put("modId", mbbrNo);
        pMap.put("mbbrNo", mbbrNo);
        pMap.put("refToken", refToken);
        // cMemberMapper.updateMemberRefToken(pMap);
    }




}
