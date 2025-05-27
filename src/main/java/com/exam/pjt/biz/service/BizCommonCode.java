package com.exam.pjt.biz.service;

import java.util.List;
import java.util.Map;

import com.exam.pjt.biz.dto.CommonCodeDTO;
import com.exam.pjt.biz.dto.CommonCodeGrpDTO;
import com.exam.pjt.biz.dto.SrchCommonCodeDTO;

/**
 *	공통코드 Biz 로직 서비스
 *
 */
public interface BizCommonCode {

    /**
     * 공통코드그룹 저장데이터 유효성검사
     * @param pMap
     * @throws Exception
     */
    public void validationSaveCommonCodeGrpData( Map<String, Object> pMap ) throws Exception;

    /**
     * 공통코드그룹 데이터 생성
     * @param pAdminId : 관리자ID
     * @param pMap : 공통코드그룹정보
     * @return
     * @throws Exception
     */
    public CommonCodeGrpDTO makeCommonCodeGrpSaveData( String pAdminId, Map<String, Object> pMap ) throws Exception;

    /**
     * 공통코드그룹 등록/수정/삭제 처리
     * @param pCommonCodeGrpDT : 공통코드그룹 저장 처리 대상 데이터
     * @return
     * @throws Exception
     */
    public boolean executeSaveCommonCodeGrpProc( CommonCodeGrpDTO pCommonCodeGrpDT ) throws Exception;

    /**
    * 공통 코드 그룹 목록 조회
    * @param pSrchCommonCodeDTO
    * @return
    * @throws Exception
    */
    public List<CommonCodeGrpDTO> getCommonCodeGrpList( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param pCommCdGrpCd
     * @return CommonCodeDTO : 공통코드그룹코드
     * @throws Exception
     */
     public List<CommonCodeDTO> getCommonCodeList( String pCommCdGrpCd ) throws Exception;

     /**
      * 공통 코드 정보 조회
      * @param pCommCdGrpCd
      * @param pCommCd
      * @return CommonCodeDTO
      * @throws Exception
      */
     public CommonCodeDTO getCommonCodeInfo( String pCommCdGrpCd, String pCommCd ) throws Exception;

      /**
       * 공통코드 저장데이터 유효성검사
       * @param pAdminId : 관리자ID
       * @param pCommCdGrpId : 공통코드그룹ID
       * @param pCommCdGrpCd : 공통코드그룹코드
       * @param pAlCommCdList : 공통코드저장데이터
       * @throws Exception
       */
      public void validationSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pAlCommCdList ) throws Exception;

      /**
       * 공통코드 저장 데이터 생성
       * @param pAdminId : 관리자ID
       * @param pCommCdGrpId : 공통코드그룹ID
       * @param pCommCdGrpCd : 공통코드그룹CD
       * @param pCommCdList : 공통코드목록
       * @return
       * @throws Exception
       */
      public List<CommonCodeDTO> makeSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pCommCdList ) throws Exception;

      /**
       * 공통코드 등록/수정/삭제 처리
       * @param pAlCommonCodeDTO : 공통코드 처리 대상 데이터
       * @return boolean
       * @throws Exception
       */
      public boolean executeSaveCommonCodeProc( List<CommonCodeDTO> pAlCommonCodeDTO ) throws Exception;
}
