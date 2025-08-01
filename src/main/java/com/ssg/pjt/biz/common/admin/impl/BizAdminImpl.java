package com.ssg.pjt.biz.common.admin.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchAdminDTO;
import com.ssg.pjt.biz.common.admin.mapper.BizAdminMapper;
import com.ssg.pjt.biz.common.login.BizLogin;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizAdminImpl implements BizAdmin {

    private final BizAdminMapper bizAdminMapper;

    /**
     * 관리자 정보 조회
     * @param adminMstUUID : 관리자고유ID
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminDTO findOneByAdminMstUUID(String adminMstUUID) throws Exception {
        SrchAdminDTO srchAdminDTO = SrchAdminDTO.builder()
                .srchAdminUuid(adminMstUUID)
                .build();
        return bizAdminMapper.findOne(srchAdminDTO);
    }

    /**
     * 관리자 정보 조회
     * @param adminLoginId : 관리자ID
     * @param adminPwd : 관리자 비밀번호
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminDTO findOne(String adminLoginId, String adminPwd) throws Exception {
        SrchAdminDTO srchAdminDTO = SrchAdminDTO.builder()
                .srchAdminLoginId(adminLoginId)
                .srchAdminPw(adminPwd)
                .build();
        return bizAdminMapper.findOne( srchAdminDTO );
    }


    @Override
    public BizAdminDTO findOneByLoginId(String adminLoginId) throws Exception {
        SrchAdminDTO srchAdminDTO = SrchAdminDTO.builder()
                .srchAdminLoginId(adminLoginId)
                .build();
        return bizAdminMapper.findOne( srchAdminDTO );
    }
}
