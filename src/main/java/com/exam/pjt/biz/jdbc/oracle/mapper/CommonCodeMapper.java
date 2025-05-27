package com.exam.pjt.biz.jdbc.oracle.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.exam.pjt.biz.dto.CommonCodeDTO;
import com.exam.pjt.biz.dto.SrchCommonCodeDTO;

/**
 * 공통코드 Mapper
 *
 */
@Mapper
public interface CommonCodeMapper {

    /**
    * 공통코드정보 등록처리
    * @param CommonCodeDTO : 공통코드DTO
    * @throws Exception
    */
    public void insertCommonCode( CommonCodeDTO pCommonCodeDTO ) throws Exception;
    /**
     * 공통코드정보 수정처리
     * @param CommonCodeDTO : 공통코드DTO
     * @throws Exception
     */
    public void updateCommonCode( CommonCodeDTO pCommonCodeDTO ) throws Exception;
    /**
     * 공통코드정보 삭제처리
     * @param CommonCodeDTO : 공통코드DTO
     * @throws Exception
     */
    public void deleteCommonCode( CommonCodeDTO pCommonCodeDTO ) throws Exception;
    /**
     * 공통코드정보조회
     * @param SrchCommonCodeDTO : 공통코드 조회 조건 DTO
     * @param SrchCommonCodeDTO.srchCommCdGrpCd : 공통코드그룹코드
     * @param SrchCommonCodeDTO.srchCommCd : 공통코드
     * @throws Exception
     */
    public CommonCodeDTO selectCommonCodeInfo( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;
    /**
     * 공통코드정보목록조회
     * @param SrchCommonCodeDTO : 공통코드 조회 조건 DTO
     * @param SrchCommonCodeDTO.srchCommCdGrpCd : 공통코드그룹코드
     * @param SrchCommonCodeDTO.srchCommCdNm : 공통코드명
     * @throws Exception
     */
    public List<CommonCodeDTO> selectCommonCodeList( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통코드 Count 조회
     * @param SrchCommonCodeDTO : 공통코드 조회 조건 DTO
     * @param SrchCommonCodeDTO.srchCommCdGrpCd : 공통코드그룹코드
     * @param SrchCommonCodeDTO.srchCommCd : 공통코드
     * @return
     * @throws Exception
     */
    public int selectCommonCodeCnt( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;
}
