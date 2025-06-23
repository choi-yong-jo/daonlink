package com.ssg.pjt.bo.web.sysManage.service.impl;


import com.ssg.pjt.biz.dto.MngrManageDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.MngrManageMapper;
import com.ssg.pjt.bo.web.sysManage.service.MngrManageService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class MngrManageServiceImpl implements MngrManageService {

    @Autowired
    private  MngrManageMapper mngrManageMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public List<MngrManageDTO> getAdminList(MngrManageDTO searchDto) throws Exception {
        log.debug("관리자 목록 조회 서비스 - 검색조건: {}", searchDto);
        return mngrManageMapper.selectAdminList(searchDto);
    }

    @Override
    public int getAdminCount(MngrManageDTO searchDto) throws Exception {
        log.debug("관리자 총 건수 조회 서비스 - 검색조건: {}", searchDto);
        return mngrManageMapper.selectAdminCount(searchDto);
    }

    @Override
    public void createAdmin(MngrManageDTO adminDto) throws Exception {
        log.debug("관리자 등록 서비스 - {}", adminDto);


//        // 비밀번호 암호화
//        if (adminDto.getAdminPw() != null && !adminDto.getAdminPw().isEmpty()) {
//            String encodedPassword = passwordEncoder.encode(adminDto.getAdminPw());
//            adminDto.setAdminPw(encodedPassword);
//        }


        mngrManageMapper.insertAdmin(adminDto);
        log.info("관리자 등록 완료 - adminUuid: {}", adminDto.getAdminUuid());
    }

    /**
     * 관리자 상세조회
     * @param detailDto 관리자 정보
     * @throws Exception
     */
    @Override
    public MngrManageDTO getAdminDetail(MngrManageDTO detailDto) throws Exception {

        log.debug("관리자 목록 조회 서비스 - 검색조건: {}", detailDto);
        return mngrManageMapper.selectAdminDetail(detailDto);
    }
    /**
     * 관리자 수정
     */
    @Override
    public void updateAdmin(MngrManageDTO adminDto) throws Exception {
        mngrManageMapper.updateAdmin(adminDto);
    }
    /**
     * 관리자 삭제
     */
    @Override

    public int deleteAdmins(List<String> adminUuids, String modrUuid) throws Exception {
        return mngrManageMapper.deleteAdmins(adminUuids, modrUuid);
    }
    /**
     * 로그인ID 중복 체크
     */
    @Override
    public boolean checkLoginIdDuplicate(String adminLoginId, String excludeAdminUuid) throws Exception {
        int count = mngrManageMapper.checkLoginIdDuplicate(adminLoginId, excludeAdminUuid);
        return count > 0;
    }
}
