package com.ssg.pjt.platform.backoffice.api.system.commonCode.service;

import com.ssg.pjt.platform.backoffice.api.common.commonCode.dto.req.ReqCommonCodeListDTO;
import com.ssg.pjt.platform.backoffice.api.common.commonCode.dto.res.ResCommonCodeListDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.res.*;

public interface CommonCodeService {

    /**
     * 공통코드 목록 조회
     * @param pReqCommonCodeListDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    ResCommonCodeListDTO getCommonCodeList(ReqCommonCodeListDTO pReqCommonCodeListDTO) throws Exception;

    /**
     * 공통 코드 마스터 - 목록 조회
     * @param pReqCommonCodeGrpListDTO
     * @return
     * @throws Exception
     */
    ResCommonCodeGrpListDTO getCommonCodeGrpList(ReqCommonCodeGrpListDTO pReqCommonCodeGrpListDTO) throws Exception;

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    ResCommonCodeGrpDTO getCommonCodeGrp(ReqCommonCodeGrpDTO pReqCommonCodeGrpDTO) throws Exception;

    /**
     * 공통 코드 상세 - 단건 조회
     */
    ResCommonCodeGrpDtlDTO getCommonCodeGrpDtl(ReqCommonCodeGrpDtlDTO pReqCommonCodeGrpDtlDTO) throws Exception;

    /**
     * 공통코드 마스터 저장 처리
     * @param pRegistId
     * @param pReqSaveCommonCodeGrpDTO
     * @return
     * @throws Exception
     */
    ResSaveCommonCodeGrpDTO saveCommonCodeGrp(String pRegistId, ReqSaveCommonCodeGrpDTO pReqSaveCommonCodeGrpDTO) throws Exception;

    /**
     * 시스템 관리 > 공통코드 관리
     * 공통코드 그룹 상세 목록 조회
     * @param pReqCommonCodeGrpDtlListDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    ResCommonCodeGrpDtlListDTO getCommonCodeGrpDtlList(ReqCommonCodeGrpDtlListDTO pReqCommonCodeGrpDtlListDTO) throws Exception;


    /**
     * 공통코드 상세 저장/수정 처리
     * @param pRegistId
     * @param pReqSaveCommonCodeGrpDtlDTO
     * @return
     * @throws Exception
     */
    ResSaveCommonCodeGrpDtlDTO saveCommonCodeGrpDtl(String pRegistId, ReqSaveCommonCodeGrpDtlDTO pReqSaveCommonCodeGrpDtlDTO) throws Exception;

    /**
     * 공통코드 그룹 삭제 처리
     * @param pRegistId
     * @param pReqRemoveCommonCodeGrpDTO
     * @return
     * @throws Exception
     */
    ReqRemoveCommonCodeGrpDTO removeCommonCodeGrp(String pRegistId, ReqRemoveCommonCodeGrpDTO pReqRemoveCommonCodeGrpDTO) throws Exception;
    /**
     * 공통코드 상세 삭제 처리
     * @param pRegistId
     * @param pReqRemoveCommCodeGrpDtlDTO
     * @return
     * @throws Exception
     */
    ResRemoveCommonCodeGrpDtlDTO removeCommonCodeGrpDtl(String pRegistId, ReqRemoveCommCodeGrpDtlDTO pReqRemoveCommCodeGrpDtlDTO) throws Exception;
}
