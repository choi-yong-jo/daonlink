package com.ssg.pjt.biz.common.commonCode.mapper;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BizCommonCodeDtlMapper {

    /**
     * 공통 코드 목록 조회 by 그룹 코드 UUID
     */
    List<BizCommonCodeDtlDTO> findList( SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회 by 그룹 코드 UUID
     */
    BizCommonCodeDtlDTO findOne( SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 상세 등록 처리
     * @param pBizCommonCodeDtlDTO
     * @throws Exception
     */

    void insertCommCdDtl( BizCommonCodeDtlDTO pBizCommonCodeDtlDTO ) throws Exception;
    /**
     * 공통 코드 상세 수정 처리
     * @param pBizCommonCodeDtlDTO
     * @throws Exception
     */

    void updateCommCdDtl( BizCommonCodeDtlDTO pBizCommonCodeDtlDTO ) throws Exception;

    /**
     * 공통코드 중복 검사
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    int countByCommCd( SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 추가
     */
    void insertCommonCode(BizCommonCodeDtlDTO cBizCommonCodeDtlDTO);

    /**
     * 공통 코드 수정
     */
    void updateCommonCode(BizCommonCodeDtlDTO cBizCommonCodeDtlDTO);

    /**
     * 공통 코드 일괄 삭제 by UUIDs
     */
    void updateCommonCodesDelYnByUuids(@Param("commCdDtlUuids") List<String> commCdDtlUuids,
                                       @Param("modrUuid") String modrUuid);

    /**
     * 공통 코드 일괄 삭제
     */
    void updateCommonCodesDelYnByCommCdGrpUuids(@Param("commCdGrpUuids") List<String> commCdGrpUuids,
                                                @Param("modrUuid") String modrUuid);

    /**
     * 공통 코드 아이디와 이름 중복 건수 조회
     */
    int countByCommCdIdOrCommCdNm(@Param("commCdGrpUuid") String commCdGrpUuid,
                                  @Param("commCdDtlUuid") String commCdDtlUuid,
                                  @Param("commCd") String commCd,
                                  @Param("commCdNm") String commCdNm);
}
