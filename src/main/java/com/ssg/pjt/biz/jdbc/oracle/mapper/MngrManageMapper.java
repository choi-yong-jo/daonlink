package com.ssg.pjt.biz.jdbc.oracle.mapper;


import com.ssg.pjt.biz.dto.MngrManageDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


public interface MngrManageMapper {

    /**
     * 관리자 목록 조회
     * @param searchDto 검색 조건
     * @return List<MngrManageDTO>
     */
    List<MngrManageDTO> selectAdminList(MngrManageDTO searchDto);

    /**
     * 관리자 총 건수 조회
     * @param searchDto 검색 조건
     * @return int
     */
    int selectAdminCount(MngrManageDTO searchDto);


    /**
     * 관리자 등록
     * @param adminDto 관리자 정보
     */
    void insertAdmin(MngrManageDTO adminDto);

    
    /**
     * 관리자 상세 조회
     * @param params 검색 조건
     * @return List<MngrManageDTO>
     */
    MngrManageDTO selectAdminDetail(MngrManageDTO params);

    /**
     * 관리자 수정
     */
    void updateAdmin(MngrManageDTO adminDto);

    /**
     * 관리자 삭제 (다중)
     */
    int deleteAdmins(@Param("adminUuids") List<String> adminUuids, @Param("modrUuid") String modrUuid);

    /**
     * 로그인ID 중복 체크
     */
    int checkLoginIdDuplicate(@Param("adminLoginId") String adminLoginId, @Param("excludeAdminUuid") String excludeAdminUuid);
}
