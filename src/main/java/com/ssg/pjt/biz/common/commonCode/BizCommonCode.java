package com.ssg.pjt.biz.common.commonCode;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;

import java.util.List;
import java.util.Map;

public interface BizCommonCode {

    /**
     * 공통코드 마스터 정보 조회
     * @param sCommCdGrpId : 공통코드그룹id
     * @return BizCommonCodeMstDTO
     * @throws Exception
     */
    BizCommonCodeMstDTO findOneByCommCdGrpId( String sCommCdGrpId ) throws Exception;
//
//    /**
//     * 공통코드그룹 저장데이터 유효성검사
//     * @param pMap
//     * @throws Exception
//     */
//    void validationSaveCommonCodeGrpData( Map<String, Object> pMap ) throws Exception;
//
//    /**
//     * 공통코드그룹 데이터 생성
//     * @param pAdminId : 관리자ID
//     * @param pMap : 공통코드그룹정보
//     * @return
//     * @throws Exception
//     */
//    BizCommonCodeMstDTO makeCommonCodeGrpSaveData(String pAdminId, Map<String, Object> pMap ) throws Exception;
//
//    /**
//     * 공통코드그룹 등록/수정/삭제 처리
//     * @param cBizCommonCodeMstDTO : 공통코드그룹 저장 처리 대상 데이터
//     * @return
//     * @throws Exception
//     */
//    boolean executeSaveCommonCodeGrpProc( BizCommonCodeMstDTO cBizCommonCodeMstDTO ) throws Exception;
//
//    /**
//     * 공통 코드 그룹 목록 조회
//     * @param pSrchCommonCodeDTO
//     * @return
//     * @throws Exception
//     */
//    List<BizCommonCodeMstDTO> getCommonCodeGrpList(SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return List<BizCommonCodeDtlDTO>
     * @throws Exception
     */
    List<BizCommonCodeDtlDTO> getCommonCodeList( SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param sSrchCommCdGrpId
     * @return List<BizCommonCodeDtlDTO>
     * @throws Exception
     */
    List<BizCommonCodeDtlDTO> getCommonCodeList( String sSrchCommCdGrpId ) throws Exception;
//
//    /**
//     * 공통 코드 정보 조회
//     * @param pCommCdGrpCd
//     * @param pCommCd
//     * @return CommonCodeDTO
//     * @throws Exception
//     */
//    BizCommonCodeDtlDTO getCommonCodeInfo( String pCommCdGrpCd, String pCommCd ) throws Exception;
//
//    /**
//     * 공통코드 저장데이터 유효성검사
//     * @param pAdminId : 관리자ID
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @param pCommCdGrpCd : 공통코드그룹코드
//     * @param pAlCommCdList : 공통코드저장데이터
//     * @throws Exception
//     */
//    void validationSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pAlCommCdList ) throws Exception;
//
//    /**
//     * 공통코드 저장 데이터 생성
//     * @param pAdminId : 관리자ID
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @param pCommCdGrpCd : 공통코드그룹CD
//     * @param pCommCdList : 공통코드목록
//     * @return
//     * @throws Exception
//     */
//    List<BizCommonCodeDtlDTO> makeSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pCommCdList ) throws Exception;
//
//    /**
//     * 공통코드 등록/수정/삭제 처리
//     * @param pAlCommonCodeDTO : 공통코드 처리 대상 데이터
//     * @return boolean
//     * @throws Exception
//     */
//    boolean executeSaveCommonCodeProc( List<BizCommonCodeDtlDTO> pAlCommonCodeDTO ) throws Exception;
}
