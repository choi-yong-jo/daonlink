package com.ssg.pjt.platform.backoffice.api.system.commonCode.service;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.ssg.pjt.core.utils.StringUtils.isNull;

public interface CommonCodeService {

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    ResCommonCodeDTO getCommonCodeList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception;

    /**
     * 공통 코드 마스터 - 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeDTO getCommonCodeMasterList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception;

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    ResCommonCodeDTO getCommonCodeMaster(String pSrchCommCdGrpId) throws Exception;

    /**
     * 공통 코드 상세 - 단건 조회
     * @param pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @param pCommCdDtlUuid :	공통코드상세고유ID
     */
    ResCommonCodeDTO getCommonCodeDetail(String pCommCdGrpUuid, String pCommCdDtlUuid) throws Exception;

    /**
     * 공통코드 마스터 저장 처리
     * @param pRegistId
     * @param pReqCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeDTO saveCommonCodeMaster(String pRegistId, ReqCommonCodeMstDTO pReqCommonCodeMstDTO) throws Exception;

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    ResCommonCodeDTO getCommonCodeDetailList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception;


    /**
     * 공통코드 상세 저장 처리
     * @param pRegistId
     * @param pReqCommonCodeDtlDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeDTO saveCommonCodeDetail(String pRegistId, ReqCommonCodeDtlDTO pReqCommonCodeDtlDTO) throws Exception;

    /**
     * 공통코드 그룹 삭제 처리
     * @param pRegistId
     * @param pReqRemoveCommCdDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeDTO removeCommonCodeMaster(String pRegistId, ReqRemoveCommCdDTO pReqRemoveCommCdDTO) throws Exception;
    /**
     * 공통코드 상세 삭제 처리
     * @param pRegistId
     * @param pReqRemoveCommCdDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeDTO removeCommonCodeDetail(String pRegistId, ReqRemoveCommCdDTO pReqRemoveCommCdDTO) throws Exception;
}
