package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.AdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.dto.AdminAuthGrpMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;

import java.util.List;
import java.util.Map;

public interface AuthorManageMapper {

    /**
     * 지정된 파라미터를 기준으로 관리자 권한 그룹의 메뉴 마스터 정보를 조회합니다.
     *
     * @param params 관리자 권한 그룹 마스터 리스트를 가져오기 위해 필요한 필터 조건과 파라미터를 포함한 맵.
     * @return 해당 관리자 권한 그룹의 메뉴 상세 정보를 나타내는 AdminAuthGrpMstDTO 객체 리스트.
     */
    List<AdminAuthGrpMstDTO> selectAdminAuthGrpMstList(Map<String, Object> params);

    /**
     * 지정된 파라미터를 기준으로 관리자 권한 그룹의 메뉴 상세 정보를 조회합니다.
     *
     * @param params 관리자 권한 그룹 메뉴 상세 리스트를 가져오기 위해 필요한 필터 조건과 파라미터를 포함한 맵.
     * @return 해당 관리자 권한 그룹의 상세 메뉴 정보를 나타내는 AdminAuthGrpDtlDTO 객체 리스트.
     */
    List<AdminAuthGrpDtlDTO> selectAdminAuthGrpDtlList(Map<String, Object> params);

    /**
     * 특정 권한 파라미터와 매핑된 메뉴 정보를 조회합니다.
     *
     * @param params 권한 메뉴 매핑을 조회하기 위해 필요한 필터 조건과 파라미터를 포함한 맵.
     * @return 지정된 권한 파라미터와 연관된 메뉴 정보를 나타내는 AuthMenuMppDTO 객체 리스트.
     */
    List<AuthMenuMppDTO> selectAuthMenuMppList(Map<String, Object> params);

    /**
     * 권한 그룹 저장
     * @param params
     * @return
     */
    int insertAdminAuthGrpMst(Map<String, Object> params);

    /**
     * 권한 상세 저장
     * @param params
     * @return
     */
    int insertAdminAuthGrpDtl(Map<String, Object> params);

    /**
     * 권한별 메뉴 매핑 저장
     * @param params
     * @return
     */
    int insertAuthMenuMpp(Map<String, Object> params);

}