package com.daon.pjt.platform.api.bo.system.commonCode.service.impl;

import com.daon.pjt.biz.common.commonCode.BizCommonCode;
import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizSrchCommonCodeDTO;
import com.daon.pjt.core.config.exception.ValidationCheckException;
import com.daon.pjt.core.constant.ResultCode;
import com.daon.pjt.core.utils.ConvertUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.common.commonCode.dto.req.ReqCommonCodeListDTO;
import com.daon.pjt.platform.api.bo.common.commonCode.dto.res.ResCommonCodeListDTO;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.CommonCodeDtlDTO;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.CommonCodeGrpDTO;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.CommonCodeGrpDtlListDTO;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.CommonCodeGrpListDTO;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.req.*;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.res.*;
import com.daon.pjt.platform.api.bo.system.commonCode.service.CommonCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.daon.pjt.core.constant.ResultCode.E9100;

@Slf4j
@Service(value = "BackofficeCommonCodeService")
@RequiredArgsConstructor
public class CommonCodeServiceImpl implements CommonCodeService {

    private final BizCommonCode cBizCommonCode;

    /**
     * 공통코드 목록 조회
     *
     * @param cReqCommonCodeListDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeListDTO getCommonCodeList(ReqCommonCodeListDTO cReqCommonCodeListDTO) throws Exception {

        List<BizCommonCodeDtlDTO> rsList = cBizCommonCode.getCommonCodeList(cReqCommonCodeListDTO.getSrchCommCdGrpId());

        return getResCommonCodeDTO(rsList);
    }

    private ResCommonCodeListDTO getResCommonCodeDTO(List<BizCommonCodeDtlDTO> rsList) {
        List<CommonCodeDtlDTO> alCommCdDtlList = new ArrayList<>();
        for (BizCommonCodeDtlDTO rsDTO : rsList) {
            CommonCodeDtlDTO cCommonCodeDtlDTO = (CommonCodeDtlDTO) ConvertUtils.dataObjectToDataObject(rsDTO, CommonCodeDtlDTO.class);
            alCommCdDtlList.add(cCommonCodeDtlDTO);
        }

        return ResCommonCodeListDTO.builder()
                .commCdList(alCommCdDtlList)
                .build();
    }

    /**
     * 공통 코드 마스터 - 목록 조회
     *
     * @param pCommonCodeMasterList
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeGrpListDTO getCommonCodeGrpList(ReqCommonCodeGrpListDTO pCommonCodeMasterList) throws Exception {

        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpId(pCommonCodeMasterList.getSrchCommCdGrpId())
                .srchCommCdGrpNm(pCommonCodeMasterList.getSrchCommCdGrpNm())
                .srchDelYn(pCommonCodeMasterList.getSrchDelYn())
                .build();

        List<BizCommonCodeMstDTO> rsCommonCodeMstList = cBizCommonCode.getCommonCodeGrpList(cBizSrchCommonCodeDTO);

        List<CommonCodeGrpListDTO> alCommonCodeGrpList = new ArrayList<>();
        for (BizCommonCodeMstDTO rsDTO : rsCommonCodeMstList) {
            CommonCodeGrpListDTO cCommonCodeGrpListDTO = CommonCodeGrpListDTO.builder()
                    .commCdGrpUuid(rsDTO.getCommCdGrpUuid())
                    .commCdGrpNm(rsDTO.getCommCdGrpNm())
                    .commCdGrpId(rsDTO.getCommCdGrpId())
                    .commCdGrpDesc(rsDTO.getCommCdGrpDesc())
                    .delYn(rsDTO.getDelYn())
                    .crtrNm(rsDTO.getCrtrNm())
                    .crtrDttm(rsDTO.getCrtnDttm())
                    .build();

            alCommonCodeGrpList.add(cCommonCodeGrpListDTO);
        }

        return ResCommonCodeGrpListDTO.builder()
                .commCdGrpList(alCommonCodeGrpList)
                .build();
    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Override
    public ResCommonCodeGrpDTO getCommonCodeGrp(ReqCommonCodeGrpDTO pReqCommonCodeGrpDTO) throws Exception {

        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID(pReqCommonCodeGrpDTO.getSrchCommCdGrpUuid());

        CommonCodeGrpDTO cCommonCodeGrpDTO = CommonCodeGrpDTO.builder()
                .commCdGrpUuid(rsBizCommonCodeMstDTO.getCommCdGrpUuid())
                .commCdGrpId(rsBizCommonCodeMstDTO.getCommCdGrpId())
                .commCdGrpNm(rsBizCommonCodeMstDTO.getCommCdGrpNm())
                .commCdGrpDesc(rsBizCommonCodeMstDTO.getCommCdGrpDesc())
                .ref01(rsBizCommonCodeMstDTO.getRef01())
                .ref02(rsBizCommonCodeMstDTO.getRef02())
                .ref03(rsBizCommonCodeMstDTO.getRef03())
                .ref04(rsBizCommonCodeMstDTO.getRef04())
                .ref05(rsBizCommonCodeMstDTO.getRef05())
                .ref06(rsBizCommonCodeMstDTO.getRef06())
                .ref07(rsBizCommonCodeMstDTO.getRef07())
                .ref08(rsBizCommonCodeMstDTO.getRef08())
                .ref09(rsBizCommonCodeMstDTO.getRef09())
                .ref10(rsBizCommonCodeMstDTO.getRef10())
                .sortSeq(rsBizCommonCodeMstDTO.getSortSeq())
                .delYn(rsBizCommonCodeMstDTO.getDelYn())
                .build();

        return ResCommonCodeGrpDTO.builder()
                .commCdGrp(cCommonCodeGrpDTO)
                .build();
    }

    /**
     * 공통 코드 상세 - 단건 조회
     */
    @Override
    public ResCommonCodeGrpDtlDTO getCommonCodeGrpDtl(ReqCommonCodeGrpDtlDTO pReqCommonCodeGrpDtlDTO) throws Exception {
        String sCommCdGrpUuid = pReqCommonCodeGrpDtlDTO.getSrchCommCdGrpUuid();
        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID(sCommCdGrpUuid);

        if (rsBizCommonCodeMstDTO == null) {
            throw new ValidationCheckException(E9100, ResultCode.E9100_MSG);
        }

        BizCommonCodeDtlDTO rsBizCommonCodeDtlDTO = cBizCommonCode.getCommonCodeDetail(sCommCdGrpUuid, pReqCommonCodeGrpDtlDTO.getSrchCommCdDtlUuid());

        CommonCodeDtlDTO cCommonCodeDtlDTO = CommonCodeDtlDTO.builder()
                .commCdGrpUuid(rsBizCommonCodeDtlDTO.getCommCdGrpUuid())
                .commCdDtlUuid(rsBizCommonCodeDtlDTO.getCommCdDtlUuid())
                .commCd(rsBizCommonCodeDtlDTO.getCommCd())
                .commCdNm(rsBizCommonCodeDtlDTO.getCommCdNm())
                .commCdDesc(rsBizCommonCodeDtlDTO.getCommCdDesc())
                .ref01(rsBizCommonCodeDtlDTO.getRef01())
                .ref02(rsBizCommonCodeDtlDTO.getRef02())
                .ref03(rsBizCommonCodeDtlDTO.getRef03())
                .ref04(rsBizCommonCodeDtlDTO.getRef04())
                .ref05(rsBizCommonCodeDtlDTO.getRef05())
                .ref06(rsBizCommonCodeDtlDTO.getRef06())
                .ref07(rsBizCommonCodeDtlDTO.getRef07())
                .ref08(rsBizCommonCodeDtlDTO.getRef08())
                .ref09(rsBizCommonCodeDtlDTO.getRef09())
                .ref10(rsBizCommonCodeDtlDTO.getRef10())
                .sortSeq(rsBizCommonCodeDtlDTO.getSortSeq())
                .build();


        return ResCommonCodeGrpDtlDTO.builder()
                .commCdDtl(cCommonCodeDtlDTO)
                .build();
    }

    /**
     * 공통코드 마스터 저장 처리
     *
     * @param pRegistId
     * @param pReqSaveCommonCodeGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResSaveCommonCodeGrpDTO saveCommonCodeGrp(String pRegistId, ReqSaveCommonCodeGrpDTO pReqSaveCommonCodeGrpDTO) throws Exception {

        BizCommonCodeMstDTO cBizCommonCodeMstDTO = BizCommonCodeMstDTO.builder()
                .commCdGrpUuid(pReqSaveCommonCodeGrpDTO.getCommCdGrpUuid())
                .commCdGrpId(pReqSaveCommonCodeGrpDTO.getCommCdGrpId())
                .commCdGrpNm(pReqSaveCommonCodeGrpDTO.getCommCdGrpNm())
                .commCdGrpDesc(pReqSaveCommonCodeGrpDTO.getCommCdGrpDesc())
                .ref01(pReqSaveCommonCodeGrpDTO.getRef01())
                .ref02(pReqSaveCommonCodeGrpDTO.getRef02())
                .ref03(pReqSaveCommonCodeGrpDTO.getRef03())
                .ref04(pReqSaveCommonCodeGrpDTO.getRef04())
                .ref05(pReqSaveCommonCodeGrpDTO.getRef05())
                .ref06(pReqSaveCommonCodeGrpDTO.getRef06())
                .ref07(pReqSaveCommonCodeGrpDTO.getRef07())
                .ref08(pReqSaveCommonCodeGrpDTO.getRef08())
                .ref09(pReqSaveCommonCodeGrpDTO.getRef09())
                .ref10(pReqSaveCommonCodeGrpDTO.getRef10())
                .build();

        cBizCommonCode.executeSaveCommonCodeMst(pRegistId, cBizCommonCodeMstDTO);

        return ResSaveCommonCodeGrpDTO.builder()
                .commCdGrpUuid(cBizCommonCodeMstDTO.getCommCdGrpUuid())
                .build();
    }


    /**
     * 시스템 관리 > 공통코드 관리
     * 공통코드 그룹 상세 목록 조회
     *
     * @param pReqCommonCodeGrpDtlListDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    @Override
    public ResCommonCodeGrpDtlListDTO getCommonCodeGrpDtlList(ReqCommonCodeGrpDtlListDTO pReqCommonCodeGrpDtlListDTO) throws Exception {

        String sCommCdGrpUuid = pReqCommonCodeGrpDtlListDTO.getCommCdGrpUuid();
        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID(sCommCdGrpUuid);

        if (rsBizCommonCodeMstDTO == null) {
            throw new ValidationCheckException(E9100, "공통코드 마스터");
        }

        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(rsBizCommonCodeMstDTO.getCommCdGrpUuid())
                .build();

        List<BizCommonCodeDtlDTO> rsList = cBizCommonCode.getCommonCodeList(cBizSrchCommonCodeDTO);

        List<CommonCodeGrpDtlListDTO> alCommonCodeGrpDtlList = new ArrayList<>();
        for (BizCommonCodeDtlDTO rsDTO : rsList) {
            CommonCodeGrpDtlListDTO cCommonCodeGrpDtlListDTO = CommonCodeGrpDtlListDTO.builder()
                    .commCdGrpUuid(rsDTO.getCommCdGrpUuid())
                    .commCdDtlUuid(rsDTO.getCommCdDtlUuid())
                    .commCd(rsDTO.getCommCd())
                    .commCdNm(rsDTO.getCommCdNm())
                    .delYn(rsDTO.getDelYn())
                    .sortSeq(rsDTO.getSortSeq())
                    .crtrNm(rsDTO.getCrtrNm())
                    .crtnDttm(rsDTO.getCrtnDttm())
                    .build();

            alCommonCodeGrpDtlList.add(cCommonCodeGrpDtlListDTO);
        }


        return ResCommonCodeGrpDtlListDTO.builder()
                .commCdGrpDtlList(alCommonCodeGrpDtlList)
                .build();
    }

    @Override
    public ResSaveCommonCodeGrpDtlDTO saveCommonCodeGrpDtl(String pRegistId, ReqSaveCommonCodeGrpDtlDTO pReqSaveCommonCodeGrpDtlDTO) throws Exception {

        // BizCommonCode 공통 DTO 셋팅
        BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                .commCdDtlUuid(pReqSaveCommonCodeGrpDtlDTO.getCommCdDtlUuid())
                .commCdGrpUuid(pReqSaveCommonCodeGrpDtlDTO.getCommCdGrpUuid())
                .commCd(pReqSaveCommonCodeGrpDtlDTO.getCommCd())
                .orgCommCd(pReqSaveCommonCodeGrpDtlDTO.getOrgCommCd())
                .commCdDesc(pReqSaveCommonCodeGrpDtlDTO.getCommCdDesc())
                .commCdNm(pReqSaveCommonCodeGrpDtlDTO.getCommCdNm())
                .ref01(pReqSaveCommonCodeGrpDtlDTO.getRef01())
                .ref02(pReqSaveCommonCodeGrpDtlDTO.getRef02())
                .ref03(pReqSaveCommonCodeGrpDtlDTO.getRef03())
                .ref04(pReqSaveCommonCodeGrpDtlDTO.getRef04())
                .ref05(pReqSaveCommonCodeGrpDtlDTO.getRef05())
                .ref06(pReqSaveCommonCodeGrpDtlDTO.getRef06())
                .ref07(pReqSaveCommonCodeGrpDtlDTO.getRef07())
                .ref08(pReqSaveCommonCodeGrpDtlDTO.getRef08())
                .ref09(pReqSaveCommonCodeGrpDtlDTO.getRef09())
                .ref10(pReqSaveCommonCodeGrpDtlDTO.getRef10())
                .sortSeq(Integer.parseInt(pReqSaveCommonCodeGrpDtlDTO.getSortSeq()))
                .build();

        cBizCommonCode.executeSaveCommonCodeDtl(pRegistId, cBizCommonCodeDtlDTO);

        return ResSaveCommonCodeGrpDtlDTO.builder()
                .commCdGrpUuid(cBizCommonCodeDtlDTO.getCommCdGrpUuid())
                .build();
    }


    /**
     * 공통코드 그룹 삭제 처리
     *
     * @param pRegistId
     * @param pReqRemoveCommonCodeGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public ReqRemoveCommonCodeGrpDTO removeCommonCodeGrp(String pRegistId, ReqRemoveCommonCodeGrpDTO pReqRemoveCommonCodeGrpDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeCommonCodeGrp");
        LogUtils.info(sOperation, "pReqRemoveCommCdDTO", pReqRemoveCommonCodeGrpDTO);

        List<String> alCommCdGrpUuidList = pReqRemoveCommonCodeGrpDTO.getRemoveTargetKeyList();

        cBizCommonCode.executeCommonCodeMstRemove(pRegistId, alCommCdGrpUuidList);

        return ReqRemoveCommonCodeGrpDTO.builder()
                .removeTargetKeyList(alCommCdGrpUuidList)
                .build();
    }

    /**
     * 공통코드 상세 삭제 처리
     *
     * @param pRegistId
     * @param pReqRemoveCommCodeGrpDtlDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResRemoveCommonCodeGrpDtlDTO removeCommonCodeGrpDtl(String pRegistId, ReqRemoveCommCodeGrpDtlDTO pReqRemoveCommCodeGrpDtlDTO) throws Exception {

        String sCommCdGrpUuid = pReqRemoveCommCodeGrpDtlDTO.getCommCdGrpUuid();
        List<String> alCommCdGrpDtlUuidList = pReqRemoveCommCodeGrpDtlDTO.getRemoveTargetKeyList();
        cBizCommonCode.executeCommonCodeDtlRemove(pRegistId, sCommCdGrpUuid, alCommCdGrpDtlUuidList);

        BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                .commCdGrpUuid(sCommCdGrpUuid)
                .build();

        return ResRemoveCommonCodeGrpDtlDTO.builder()
                .commCdGrpUuid(sCommCdGrpUuid)
                .removeTargetKeyList(alCommCdGrpDtlUuidList)
                .build();
    }
}
