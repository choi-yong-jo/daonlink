package com.daon.pjt.biz.common.commonCode.impl;

import com.daon.pjt.biz.common.commonCode.BizCommonCode;
import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizSrchCommonCodeDTO;
import com.daon.pjt.biz.common.commonCode.mapper.BizCommonCodeDtlMapper;
import com.daon.pjt.biz.common.commonCode.mapper.BizCommonCodeMstMapper;
import com.daon.pjt.core.constant.ResultCode;
import com.daon.pjt.core.config.exception.ValidationCheckException;
import com.daon.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.daon.pjt.core.constant.ResultCode.E9100;


@Slf4j
@Service
@RequiredArgsConstructor
public class BizCommonCodeImpl implements BizCommonCode {

    private final BizCommonCodeMstMapper cBizCommonCodeMstMapper;
    private final BizCommonCodeDtlMapper cBizCommonCodeDtlMapper;

    /**
     * 공통코드 마스터 정보 조회
     * @param sCommCdGrpId : 공통코드그룹id
     * @return BizCommonCodeMstDTO
     * @throws Exception
     */
    @Override
    public BizCommonCodeMstDTO findOneByCommCdGrpId(String sCommCdGrpId) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpId( sCommCdGrpId )
                .build();
        return cBizCommonCodeMstMapper.findOne(cBizSrchCommonCodeDTO);
    }

    /**
     * 공통코드 마스터 정보 조회
     * @param  pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @return BizCommonCodeMstDTO
     * @throws Exception
     */
    @Override
    public BizCommonCodeMstDTO findOneByCommCdGrpUUID(String pCommCdGrpUuid) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid( pCommCdGrpUuid )
                .build();
        return cBizCommonCodeMstMapper.findOne(cBizSrchCommonCodeDTO);
    }

    /**
     * 공통 코드 그룹 목록 조회
     * @param pBizSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeMstDTO> getCommonCodeGrpList(BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception {
        return cBizCommonCodeMstMapper.findCommonCodeGrpList(pBizSrchCommonCodeDTO);
    }

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pCommCdGrpId
     * @return
     * @throws Exception
     */
    @Override
    public int countByCommCdGrpId(String pCommCdGrpId) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpId( pCommCdGrpId )
                .build();
        return cBizCommonCodeMstMapper.countByCommCdGrpId(cBizSrchCommonCodeDTO);
    }
    /**
     * 공통코드그룹ID중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCdGrpId
     * @return
     * @throws Exception
     */
    @Override
    public int countByCommCdGrpId(String pCommCdGrpUuid, String pCommCdGrpId) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
            .srchCommCdGrpUuid( pCommCdGrpUuid )
            .srchCommCdGrpId( pCommCdGrpId )
            .build();
        return cBizCommonCodeMstMapper.countByCommCdGrpId(cBizSrchCommonCodeDTO);
    }


    /**
     * 공통코드중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCd
     * @return
     * @throws Exception
     */
    @Override
    public int countByCommCd(String pCommCdGrpUuid, String pCommCd) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
            .srchCommCdGrpUuid(pCommCdGrpUuid)
            .srchCommCd(pCommCd)
            .build();
        return cBizCommonCodeDtlMapper.countByCommCd(cBizSrchCommonCodeDTO);
    }

    /**
     * 공통코드중복 count 조회
     * @param pCommCdGrpUuid
     * @param pCommCdDtlUuid
     * @param pCommCd
     * @return
     * @throws Exception
     */
    @Override
    public int countByCommCd(String pCommCdGrpUuid, String pCommCdDtlUuid, String pCommCd) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
            .srchCommCdGrpUuid(pCommCdGrpUuid)
            .srchCommCdDtlUuid(pCommCdDtlUuid)
            .srchCommCd(pCommCd)
            .build();
        return cBizCommonCodeDtlMapper.countByCommCd(cBizSrchCommonCodeDTO);
    }

    /**
     * 고통코드마스터 등록/수정 처리
     * @param pRegistId
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */
    @Override
    public void executeSaveCommonCodeMst(String pRegistId, BizCommonCodeMstDTO pBizCommonCodeMstDTO) throws Exception {


        String sCommonCodeMstUUID = pBizCommonCodeMstDTO.getCommCdGrpUuid();

        // 생성자/변경자 정보 설정
        pBizCommonCodeMstDTO.setRegistId( pRegistId );

        // 공통코드그룹고유ID 값이 null 인 경우 등록 처리
        if(StringUtils.isNull(sCommonCodeMstUUID) )
        {
            int rsCnt = this.countByCommCdGrpId( pBizCommonCodeMstDTO.getCommCdGrpId() );
            // 중복된 코드 있을 경우
            if( rsCnt > 0 )
            {
                throw new ValidationCheckException(E9100, "공통코드그룹ID");
            }

            cBizCommonCodeMstMapper.insertCommCdMst(pBizCommonCodeMstDTO);

        }
        else
        {
            int rsOrgCnt = this.countByCommCdGrpId(
                    pBizCommonCodeMstDTO.getCommCdGrpUuid()
                    , pBizCommonCodeMstDTO.getCommCdGrpId()
            );
            // 중복된 코드 있을 경우
            if( rsOrgCnt > 0 )
            {
                throw new ValidationCheckException(ResultCode.E9104, "공통코드그룹ID" );
            }

            cBizCommonCodeMstMapper.updateCommCdMst(pBizCommonCodeMstDTO);
        }


    }


    @Override
    public boolean executeCommonCodeDtlRemove( String pRegistId, String pCommCdGrpUuid ,List<String> pCommCdDtlUuidList) throws Exception {
        try {

            for( String sCommCdDtlUuid : pCommCdDtlUuidList )
            {
                BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                        .commCdGrpUuid( pCommCdGrpUuid )
                        .commCdDtlUuid( sCommCdDtlUuid )
                        .build();

                cBizCommonCodeDtlDTO.setRegistId( pRegistId );
                cBizCommonCodeDtlMapper.deleteOne(cBizCommonCodeDtlDTO);
            }

        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
    }

    /**
     * 공통 코드 목록 조회
     * @param pBizSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeDtlDTO> getCommonCodeList( BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception {
        return cBizCommonCodeDtlMapper.findList(pBizSrchCommonCodeDTO);
    }

    /**
     * 공통 코드 목록 조회
     * @param pSrchCommCdGrpId 공통코드그룹ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeDtlDTO> getCommonCodeList( String pSrchCommCdGrpId ) throws Exception {

        if( StringUtils.isNull( pSrchCommCdGrpId ) ){
            throw new ValidationCheckException(ResultCode.E9100, "공통코드그룹ID 값이 없습니다.");
        }

        BizCommonCodeMstDTO rsBizCommonCodeMstDTO = this.findOneByCommCdGrpId( pSrchCommCdGrpId );

        if( rsBizCommonCodeMstDTO == null )
        {
            throw new ValidationCheckException(E9100, "공통코드그룹코드 정보가 없습니다.");
        }

        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid( rsBizCommonCodeMstDTO.getCommCdGrpUuid() )
                .build();

        return this.getCommonCodeList(cBizSrchCommonCodeDTO);
    }

    /**
     * 공통 코드 상세 정보 조회
     * @param pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @param pCommCdDtlUuid :	공통코드상세고유ID
     * @throws Exception
     */
    @Override
    public BizCommonCodeDtlDTO getCommonCodeDetail( String pCommCdGrpUuid, String pCommCdDtlUuid ) throws Exception {
        BizSrchCommonCodeDTO cBizSrchCommonCodeDTO = BizSrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .srchCommCdDtlUuid(pCommCdDtlUuid)
                .build();

        return cBizCommonCodeDtlMapper.findOne(cBizSrchCommonCodeDTO);
    }

    /**
     * 공통코드상세 등록/수정 처리
     * @param pRegistId
     * @param pBizCommonCodeDtlDTO
     * @return
     * @throws Exception
     */
    @Override
    public void executeSaveCommonCodeDtl(String pRegistId, BizCommonCodeDtlDTO pBizCommonCodeDtlDTO) throws Exception {


        String sCommCdDtlUuid = pBizCommonCodeDtlDTO.getCommCdDtlUuid();

        // 등록/수정자 정보 설정
        pBizCommonCodeDtlDTO.setRegistId( pRegistId );

        // 공통코드상세고유ID 값이 null 인 경우 등록 처리
        if(StringUtils.isNull(sCommCdDtlUuid) ) {
            int rsCnt = this.countByCommCd(pBizCommonCodeDtlDTO.getCommCdGrpUuid()
                    , pBizCommonCodeDtlDTO.getCommCd()
            );
            // 중복된 코드 있을 경우
            if (rsCnt > 0) {
                throw new ValidationCheckException(ResultCode.E9104, "공통코드");
            }

            cBizCommonCodeDtlMapper.insertCommCdDtl(pBizCommonCodeDtlDTO);

        }
        else
        {
            // 공통코드가 변경되었을 경우
            if( !pBizCommonCodeDtlDTO.getCommCd().equals( pBizCommonCodeDtlDTO.getOrgCommCd() ) )
            {
                int rsCnt = this.countByCommCd( pBizCommonCodeDtlDTO.getCommCdGrpUuid()
                        , pBizCommonCodeDtlDTO.getCommCdDtlUuid()
                        , pBizCommonCodeDtlDTO.getCommCd() );
                // 중복된 코드 있을 경우
                if( rsCnt > 0 )
                {
                    throw new ValidationCheckException(ResultCode.E9104, "공통코드");
                }
            }

            cBizCommonCodeDtlMapper.updateCommCdDtl(pBizCommonCodeDtlDTO);
        }

    }

    /**
     * 공통코드 그룹 삭제
     * @param registId
     * @param pCommCdGrpUuidList
     * @return
     * @throws Exception
     */
    @Override
    public boolean executeCommonCodeMstRemove(String registId, List<String> pCommCdGrpUuidList) throws Exception {
        try {

            for( String sCommCdGrpUuid : pCommCdGrpUuidList)
            {
                BizCommonCodeDtlDTO cBizCommonCodeDtlDTO = BizCommonCodeDtlDTO.builder()
                        .commCdGrpUuid(sCommCdGrpUuid)
                        .build();

                // 공통코드 상세 전체 삭제
                cBizCommonCodeDtlDTO.setRegistId(registId);
                cBizCommonCodeDtlMapper.deleteOne(cBizCommonCodeDtlDTO);

                BizCommonCodeMstDTO cBizCommonCodeMstDTO = BizCommonCodeMstDTO.builder()
                        .commCdGrpUuid(sCommCdGrpUuid)
                        .build();

                // 공통코드 그룹 삭제
                cBizCommonCodeMstDTO.setRegistId(registId);
                cBizCommonCodeMstMapper.deleteOne(cBizCommonCodeMstDTO);
            }

        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
    }

}
