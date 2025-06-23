package com.ssg.pjt.bo.web.sysManage.service;

import com.ssg.pjt.biz.dto.MngrManageDTO;

import java.util.List;
import java.util.Map;

public interface MngrManageService {
    /**
     * 관리자 목록 조회
     * @param searchDto 검색 조건
     * @return List<MngrManageDTO>
     * @throws Exception
     */
    List<MngrManageDTO> getAdminList(MngrManageDTO searchDto) throws Exception;

    /**
     * 관리자 총 건수 조회
     * @param searchDto 검색 조건
     * @return int
     * @throws Exception
     */
    int getAdminCount(MngrManageDTO searchDto) throws Exception;

    /**
     * 관리자 등록
     * @param adminDto 관리자 정보
     * @throws Exception
     */
    void createAdmin(MngrManageDTO adminDto) throws Exception;

    /**
     * 관리자 상세조회
     * @param detailDto 관리자 정보
     * @throws Exception
     */
    MngrManageDTO getAdminDetail(MngrManageDTO detailDto) throws Exception;

    /**
     * 관리자 수정
     */
    void updateAdmin(MngrManageDTO adminDto) throws Exception;

    /**
     * 관리자 삭제 (다중)
     */
    int deleteAdmins(List<String> adminUuids, String modrUuid) throws Exception;

    /**
     * 로그인ID 중복 체크
     */
    boolean checkLoginIdDuplicate(String adminLoginId, String excludeAdminUuid) throws Exception;
}
