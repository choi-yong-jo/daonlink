package com.ssg.pjt.biz.common.commonCode;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;

import java.util.List;

public interface BizCommonCode {

    /**
     * 공통코드 마스터 정보 조회
     * @param pCommCdGrpId : 공통코드그룹id
     * @return BizCommonCodeMstDTO
     * @throws Exception
     */
    BizCommonCodeMstDTO findOneByCommCdGrpId( String pCommCdGrpId ) throws Exception;

    /**
     * 공통코드 마스터 정보 조회
     * @param  pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @return BizCommonCodeMstDTO
     * @throws Exception
     */
    BizCommonCodeMstDTO findOneByCommCdGrpUUID( String pCommCdGrpUuid ) throws Exception;

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pCommCdGrpId
     * @return
     * @throws Exception
     */
    int countByCommCdGrpId( String pCommCdGrpId ) throws Exception;

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCdGrpId
     * @return
     * @throws Exception
     */
    int countByCommCdGrpId(String pCommCdGrpUuid, String pCommCdGrpId ) throws Exception;


    /**
     * 공통코드중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCd
     * @return
     * @throws Exception
     */
    int countByCommCd( String pCommCdGrpUuid, String pCommCd ) throws Exception;
    /**
     * 공통코드중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCdDtlUuid
     * @param pCommCd
     * @return
     * @throws Exception
     */
    int countByCommCd( String pCommCdGrpUuid, String pCommCdDtlUuid, String pCommCd ) throws Exception;
    /**
     * 공통코드마스터 등록 처리
     * @param pRegistId
     * @param pBizCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeMstInsert( String pRegistId, BizCommonCodeMstDTO pBizCommonCodeMstDTO) throws Exception;

    /**
     * 공통코드마스터 수정 처리
     * @param pRegistId
     * @param pBizCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeMstUpdate( String pRegistId, BizCommonCodeMstDTO pBizCommonCodeMstDTO) throws Exception;

    /**
     * 공통코드상세 등록 처리
     * @param pRegistId
     * @param pBizCommonCodeDtlDTO
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeDtlInsert( String pRegistId, BizCommonCodeDtlDTO pBizCommonCodeDtlDTO) throws Exception;

    /**
     * 공통코드상세 수정 처리
     * @param pRegistId
     * @param pBizCommonCodeDtlDTO
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeDtlUpdate( String pRegistId, BizCommonCodeDtlDTO pBizCommonCodeDtlDTO) throws Exception;


    /**
     * 공통코드 그룹 삭제 처리
     * @param pRegistId
     * @param pCommCdGrpUuidList
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeMstRemove( String pRegistId, List<String> pCommCdGrpUuidList) throws Exception;

    /**
     * 공통코드상세 삭제 처리
     * @param pRegistId
     * @param pCommCdGrpUuid
     * @param pCommCdDtlUuidList
     * @return
     * @throws Exception
     */
    boolean executeCommonCodeDtlRemove( String pRegistId, String pCommCdGrpUuid ,List<String> pCommCdDtlUuidList) throws Exception;

    /**
     * 공통 코드 그룹 목록 조회
     * @param pSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    List<BizCommonCodeMstDTO> getCommonCodeGrpList(SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param pSrchCommonCodeDTO
     * @return List<BizCommonCodeDtlDTO>
     * @throws Exception
     */
    List<BizCommonCodeDtlDTO> getCommonCodeList( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param pSrchCommCdGrpId
     * @return List<BizCommonCodeDtlDTO>
     * @throws Exception
     */
    List<BizCommonCodeDtlDTO> getCommonCodeList( String pSrchCommCdGrpId ) throws Exception;
//
    /**
     * 공통 코드 상세 정보 조회
     * @param pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @param pCommCdDtlUuid :	공통코드상세고유ID
     * @throws Exception
     */
    BizCommonCodeDtlDTO getCommonCodeDetail( String pCommCdGrpUuid, String pCommCdDtlUuid ) throws Exception;

}
