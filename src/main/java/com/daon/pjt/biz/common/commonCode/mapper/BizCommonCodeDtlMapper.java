package com.daon.pjt.biz.common.commonCode.mapper;

import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizSrchCommonCodeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCommonCodeDtlMapper {

    /**
     * 공통 코드 목록 조회 by 그룹 코드 UUID
     */
    List<BizCommonCodeDtlDTO> findList(  BizSrchCommonCodeDTO pBizSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회 by 그룹 코드 UUID
     */
    BizCommonCodeDtlDTO findOne( BizSrchCommonCodeDTO pBizSrchCommonCodeDTO ) throws Exception;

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
     * @param pBizSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    int countByCommCd(BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception;

    /**
     * 공통코드 상세 삭제 처리
     * @param pBizCommonCodeDtlDTO
     * @throws Exception
     */
    void removeOne(BizCommonCodeDtlDTO pBizCommonCodeDtlDTO ) throws Exception;

    /**
     * 공통코드 상세 삭제 처리
     * @param pBizCommonCodeDtlDTO
     * @throws Exception
     */
    void deleteOne(BizCommonCodeDtlDTO pBizCommonCodeDtlDTO ) throws Exception;

}
