package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.CommonCodeMasterDTO;
import com.ssg.pjt.biz.dto.SrchCommonCodeMasterDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 공통 코드 마스터 Mapper
 * = 그룹 코드
 */
@Mapper
public interface CommonCodeMasterMapper {

    /**
     * 공통 코드 마스터 단건 조회
     */
    CommonCodeMasterDTO selectCommonCodeMasterByUuid(String commCdGrpUuid);

    /**
     * 공통 코드 마스터 목록 조회
     */
    List<CommonCodeMasterDTO> selectCommonCodeMasterList(SrchCommonCodeMasterDTO srchCommonCodeMasterDTO);

    /**
     * 공통 코드 마스터 아이디와 이름 중복 건수 조회
     */
    int countByCommCdGrpIdOrCommCdGrpNm(@Param("commCdGrpUuid") String commCdGrpUuid,
                                        @Param("commCdGrpId") String commCdGrpId,
                                        @Param("commCdGrpNm") String commCdGrpNm);

    /**
     * 공통 코드 마스터 추가
     */
    void insertCommonCodeMaster(CommonCodeMasterDTO commonCodeMasterDTO);

    /**
     * 공통 코드 마스터 수정
     */
    void updateCommonCodeMaster(CommonCodeMasterDTO commonCodeMasterDTO);

    /**
     * 공통 코드 마스터 일괄 삭제
     */
    void updateCommonCodeMastersDelYnByUuids(@Param("commCdGrpUuids") List<String> commCdGrpUuids,
                                             @Param("modrUuid") String modrUuid);
}
