package com.ssg.pjt.platform.backoffice.api.system.commonCode.service.impl;

import com.ssg.pjt.biz.common.commonCode.BizCommonCode;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.ssg.pjt.core.constant.ResultCode.*;

@Slf4j
@Service(value = "BackofficeCommonCodeService")
@RequiredArgsConstructor
public class CommonCodeServiceImpl implements CommonCodeService {

    private final BizCommonCode cBizCommonCode;

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeDTO getCommonCodeList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception {

        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpId( cSrchCommonCodeDTO.getSrchCommCdGrpId() );

        if( rsBizCommonCodeMstDTO == null )
        {
            throw new ValidationCheckException(E9100, E9100_MSG);
        }

        cSrchCommonCodeDTO.setSrchCommCdGrpUuid( cSrchCommonCodeDTO.getSrchCommCdGrpId() );

        List<BizCommonCodeDtlDTO> rsList = cBizCommonCode.getCommonCodeList( cSrchCommonCodeDTO );

        return ResCommonCodeDTO.builder()
                .commCdDtlList( rsList )
                .build();
    }

    /**
     * 공통 코드 마스터 - 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeDTO getCommonCodeMasterList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception {
        List<BizCommonCodeMstDTO> rsCommonCodeMstList = cBizCommonCode.getCommonCodeGrpList( cSrchCommonCodeDTO );
        return ResCommonCodeDTO.builder()
                .commCdMstList( rsCommonCodeMstList )
                .build();
    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Override
    public ResCommonCodeDTO getCommonCodeMaster(String pSrchCommCdGrpUuid) throws Exception {
        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID(pSrchCommCdGrpUuid);
        return ResCommonCodeDTO.builder()
                .commCdMst( rsBizCommonCodeMstDTO )
                .build();
    }

    /**
     * 공통 코드 상세 - 단건 조회
     * @param pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @param pCommCdDtlUuid :	공통코드상세고유ID
     */
    @Override
    public ResCommonCodeDTO getCommonCodeDetail(String pCommCdGrpUuid, String pCommCdDtlUuid) throws Exception {
        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID( pCommCdGrpUuid );

        if( rsBizCommonCodeMstDTO == null )
        {
            throw new ValidationCheckException(E9100, ResultCode.E9100_MSG);
        }

        BizCommonCodeDtlDTO rsBizCommonCodeDtlDTO = cBizCommonCode.getCommonCodeDetail(pCommCdGrpUuid, pCommCdDtlUuid);

        return ResCommonCodeDTO.builder()
                .commCdDtl( rsBizCommonCodeDtlDTO )
                .build();
    }

    /**
     * 공통코드 마스터 저장 처리
     * @param pRegistId
     * @param pReqCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResCommonCodeDTO saveCommonCodeMaster(String pRegistId, ReqCommonCodeMstDTO pReqCommonCodeMstDTO) throws Exception {

        String sCommonCodeMstUUID = pReqCommonCodeMstDTO.getCommCdGrpUuid();
        // 공통코드그룹고유ID 값이 null 인 경우 등록 처리
        if(StringUtils.isNull(sCommonCodeMstUUID) )
        {
            int rsCnt = cBizCommonCode.countByCommCdGrpId( pReqCommonCodeMstDTO.getCommCdGrpId() );
            // 중복된 코드 있을 경우
            if( rsCnt > 0 )
            {
                throw new ValidationCheckException(E9100, "공통코드그룹ID");
            }

            // BizCommonCode 공통 DTO 셋팅
            BizCommonCodeMstDTO cBizCommonCodeMstDTO = BizCommonCodeMstDTO.builder()
                    .commCdGrpId( pReqCommonCodeMstDTO.getCommCdGrpId() )
                    .commCdGrpNm( pReqCommonCodeMstDTO.getCommCdGrpNm() )
                    .commCdGrpDesc( pReqCommonCodeMstDTO.getCommCdGrpDesc() )
                    .ref01(pReqCommonCodeMstDTO.getRef01())
                    .ref02(pReqCommonCodeMstDTO.getRef02())
                    .ref03(pReqCommonCodeMstDTO.getRef03())
                    .ref04(pReqCommonCodeMstDTO.getRef04())
                    .ref05(pReqCommonCodeMstDTO.getRef05())
                    .ref06(pReqCommonCodeMstDTO.getRef06())
                    .ref07(pReqCommonCodeMstDTO.getRef07())
                    .ref08(pReqCommonCodeMstDTO.getRef08())
                    .ref09(pReqCommonCodeMstDTO.getRef09())
                    .ref10(pReqCommonCodeMstDTO.getRef10())
                    .build();
            cBizCommonCode.executeCommonCodeMstInsert(pRegistId, cBizCommonCodeMstDTO);

        }
        else
        {
            int rsOrgCnt = cBizCommonCode.countByCommCdGrpId(
                    pReqCommonCodeMstDTO.getCommCdGrpUuid()
                    , pReqCommonCodeMstDTO.getCommCdGrpId()
            );
            // 중복된 코드 있을 경우
            if( rsOrgCnt > 0 )
            {
                throw new ValidationCheckException(E9104, "공통코드그룹ID" );
            }

            // BizCommonCode 공통 DTO 셋팅
            BizCommonCodeMstDTO cBizCommonCodeMstDTO = BizCommonCodeMstDTO.builder()
                    .commCdGrpUuid( pReqCommonCodeMstDTO.getCommCdGrpUuid() )
                    .commCdGrpId( pReqCommonCodeMstDTO.getCommCdGrpId() )
                    .commCdGrpNm( pReqCommonCodeMstDTO.getCommCdGrpNm() )
                    .commCdGrpDesc( pReqCommonCodeMstDTO.getCommCdGrpDesc() )
                    .ref01(pReqCommonCodeMstDTO.getRef01())
                    .ref02(pReqCommonCodeMstDTO.getRef02())
                    .ref03(pReqCommonCodeMstDTO.getRef03())
                    .ref04(pReqCommonCodeMstDTO.getRef04())
                    .ref05(pReqCommonCodeMstDTO.getRef05())
                    .ref06(pReqCommonCodeMstDTO.getRef06())
                    .ref07(pReqCommonCodeMstDTO.getRef07())
                    .ref08(pReqCommonCodeMstDTO.getRef08())
                    .ref09(pReqCommonCodeMstDTO.getRef09())
                    .ref10(pReqCommonCodeMstDTO.getRef10())
                    .build();
            cBizCommonCode.executeCommonCodeMstUpdate(pRegistId, cBizCommonCodeMstDTO);
        }

        return ResCommonCodeDTO.builder()
                .build();
    }

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    @Override
    public ResCommonCodeDTO getCommonCodeDetailList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception {

        String sSrchCommCdGrpUuid = cSrchCommonCodeDTO.getSrchCommCdGrpUuid();
        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = cBizCommonCode.findOneByCommCdGrpUUID( sSrchCommCdGrpUuid );

        if( rsBizCommonCodeMstDTO == null )
        {
            throw new ValidationCheckException(E9100, "공통코드 마스터");
        }

        List<BizCommonCodeDtlDTO> rsList = cBizCommonCode.getCommonCodeList( cSrchCommonCodeDTO );

        return ResCommonCodeDTO.builder()
                .commCdDtlList( rsList )
                .build();
    }

    @Override
    public ResCommonCodeDTO saveCommonCodeDetail(String pRegistId, ReqCommonCodeDtlDTO pReqCommonCodeDtlDTO) throws Exception {
        String sCommCdDtlUuid = pReqCommonCodeDtlDTO.getCommCdDtlUuid();
        // 공통코드상세고유ID 값이 null 인 경우 등록 처리
        if(StringUtils.isNull(sCommCdDtlUuid) )
        {
            int rsCnt = cBizCommonCode.countByCommCd( pReqCommonCodeDtlDTO.getCommCdGrpUuid()
                    , pReqCommonCodeDtlDTO.getCommCd()
            );
            // 중복된 코드 있을 경우
            if( rsCnt > 0 )
            {
                throw new ValidationCheckException(E9104, "공통코드");
            }

            // BizCommonCode 공통 DTO 셋팅
            BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                    .commCdGrpUuid(pReqCommonCodeDtlDTO.getCommCdGrpUuid())
                    .commCd(pReqCommonCodeDtlDTO.getCommCd())
                    .commCdDesc(pReqCommonCodeDtlDTO.getCommCdDesc())
                    .commCdNm(pReqCommonCodeDtlDTO.getCommCdNm())
                    .ref01(pReqCommonCodeDtlDTO.getRef01())
                    .ref02(pReqCommonCodeDtlDTO.getRef02())
                    .ref03(pReqCommonCodeDtlDTO.getRef03())
                    .ref04(pReqCommonCodeDtlDTO.getRef04())
                    .ref05(pReqCommonCodeDtlDTO.getRef05())
                    .ref06(pReqCommonCodeDtlDTO.getRef06())
                    .ref07(pReqCommonCodeDtlDTO.getRef07())
                    .ref08(pReqCommonCodeDtlDTO.getRef08())
                    .ref09(pReqCommonCodeDtlDTO.getRef09())
                    .ref10(pReqCommonCodeDtlDTO.getRef10())
                    .sortSeq( Integer.parseInt( pReqCommonCodeDtlDTO.getSortSeq() ) )
                    .build();
            cBizCommonCode.executeCommonCodeDtlInsert(pRegistId, cBizCommonCodeDtlDTO);

        }
        else
        {
            // 공통코드가 변경되었을 경우
            if( !pReqCommonCodeDtlDTO.getCommCd().equals( pReqCommonCodeDtlDTO.getOrgCommCd() ) )
            {
                int rsCnt = cBizCommonCode.countByCommCd( pReqCommonCodeDtlDTO.getCommCdGrpUuid()
                        , pReqCommonCodeDtlDTO.getCommCdDtlUuid()
                        , pReqCommonCodeDtlDTO.getCommCd() );
                // 중복된 코드 있을 경우
                if( rsCnt > 0 )
                {
                    throw new ValidationCheckException(E9104, "공통코드" );
                }
            }

            // BizCommonCode 공통 DTO 셋팅
            BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                    .commCdDtlUuid(pReqCommonCodeDtlDTO.getCommCdDtlUuid())
                    .commCdGrpUuid(pReqCommonCodeDtlDTO.getCommCdGrpUuid())
                    .commCd(pReqCommonCodeDtlDTO.getCommCd())
                    .commCdDesc(pReqCommonCodeDtlDTO.getCommCdDesc())
                    .commCdNm(pReqCommonCodeDtlDTO.getCommCdNm())
                    .ref01(pReqCommonCodeDtlDTO.getRef01())
                    .ref02(pReqCommonCodeDtlDTO.getRef02())
                    .ref03(pReqCommonCodeDtlDTO.getRef03())
                    .ref04(pReqCommonCodeDtlDTO.getRef04())
                    .ref05(pReqCommonCodeDtlDTO.getRef05())
                    .ref06(pReqCommonCodeDtlDTO.getRef06())
                    .ref07(pReqCommonCodeDtlDTO.getRef07())
                    .ref08(pReqCommonCodeDtlDTO.getRef08())
                    .ref09(pReqCommonCodeDtlDTO.getRef09())
                    .ref10(pReqCommonCodeDtlDTO.getRef10())
                    .sortSeq( Integer.parseInt( pReqCommonCodeDtlDTO.getSortSeq() ) )
                    .build();
            cBizCommonCode.executeCommonCodeDtlUpdate(pRegistId, cBizCommonCodeDtlDTO );
        }

        BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                .commCdGrpUuid(pReqCommonCodeDtlDTO.getCommCdGrpUuid())
                .build();

        return ResCommonCodeDTO.builder()
                .commCdDtl(cBizCommonCodeDtlDTO)
                .build();
    }

    @Override
    public ResCommonCodeDTO removeCommonCodeMaster(String pRegistId, ReqRemoveCommCdDTO pReqRemoveCommCdDTO) throws Exception {
        String sOperation = LogUtils.getOperation( this.getClass(), "removeCommonCodeMaster" );
        LogUtils.info( sOperation, "pReqRemoveCommCdDTO", pReqRemoveCommCdDTO );

        cBizCommonCode.executeCommonCodeMstRemove(pRegistId, pReqRemoveCommCdDTO.getCommonCodeMstList());


        return ResCommonCodeDTO.builder()
                .build();
    }

    @Override
    public ResCommonCodeDTO removeCommonCodeDetail(String pRegistId, ReqRemoveCommCdDTO pReqRemoveCommCdDTO) throws Exception {

        String sCommCdGrpUuid = pReqRemoveCommCdDTO.getSrchCommCdGrpUuid();
        cBizCommonCode.executeCommonCodeDtlRemove(pRegistId, sCommCdGrpUuid, pReqRemoveCommCdDTO.getCommCdDtlList());

        BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                .commCdGrpUuid( sCommCdGrpUuid )
                .build();

        return ResCommonCodeDTO.builder()
                .commCdDtl(cBizCommonCodeDtlDTO)
                .build();
    }
}
