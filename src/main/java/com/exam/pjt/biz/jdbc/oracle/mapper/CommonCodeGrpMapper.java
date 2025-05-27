package com.exam.pjt.biz.jdbc.oracle.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.exam.pjt.biz.dto.CommonCodeGrpDTO;
import com.exam.pjt.biz.dto.SrchCommonCodeDTO;

/**
 * 공통코드그룹 Mapper
 *
 */
@Mapper
public interface CommonCodeGrpMapper {

    /**
    * 공통 코드 그룹 등록 처리
    * @param pCommonCodeGrpDTO
    * @throws Exception
    */

    public void insertCommonCodeGrp( CommonCodeGrpDTO pCommonCodeGrpDTO ) throws Exception;
    /**
     * 공통 코드 그룹 수정 처리
     * @param pCommonCodeGrpDTO
     * @throws Exception
     */
    public void updateCommonCodeGrp( CommonCodeGrpDTO pCommonCodeGrpDTO ) throws Exception;

    /**
     * 공통 코드 그룹 삭제 처리
     * @param pCommonCodeGrpDTO
     * @throws Exception
     */
    public void deleteCommonCodeGrp( CommonCodeGrpDTO pCommonCodeGrpDTO ) throws Exception;

    /**
     * 공통코드그룹코드 Count 조회
     * @param pCommCdGrpCd : 공통코드그룹코드
     * @return
     * @throws Exception
     */
    public int selectCommonCodeGrpCdCnt( String pCommCdGrpCd ) throws Exception;
    /**
     * 공통코드그룹코드 목록 조회
     * @param SrchCommonCodeDTO : 공통코드조회조건 DTO
     * @return
     * @throws Exception
     */
    public List<CommonCodeGrpDTO> selectCommonCodeGrpList( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

}
