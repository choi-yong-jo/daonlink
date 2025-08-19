package com.ssg.pjt.biz.common.commonCode.impl;

import com.ssg.pjt.biz.common.commonCode.BizCommonCode;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.biz.common.commonCode.mapper.BizCommonCodeDtlMapper;
import com.ssg.pjt.biz.common.commonCode.mapper.BizCommonCodeMstMapper;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.ssg.pjt.core.constant.ResultCode.E9100;
import static com.ssg.pjt.core.constant.ResultCode.E9100_MSG;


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
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpId( sCommCdGrpId )
                .build();
        return cBizCommonCodeMstMapper.findOne( cSrchCommonCodeDTO );
    }

    @Override
    public BizCommonCodeMstDTO findOneByCommCdGrpUUID(String pCommCdGrpUuid) throws Exception {
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .build();
        return cBizCommonCodeMstMapper.findOne( cSrchCommonCodeDTO );
    }

    /**
     * 공통 코드 그룹 목록 조회
     * @param sSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeMstDTO> getCommonCodeGrpList(SrchCommonCodeDTO sSrchCommonCodeDTO ) throws Exception {
        return cBizCommonCodeMstMapper.findCommonCodeGrpList(sSrchCommonCodeDTO);
    }

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pCommCdGrpId
     * @return
     * @throws Exception
     */
    @Override
    public int countByCommCdGrpId(String pCommCdGrpId) throws Exception {
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpId( pCommCdGrpId )
                .build();
        return cBizCommonCodeMstMapper.countByCommCdGrpId(cSrchCommonCodeDTO);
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
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .srchCommCdGrpId( pCommCdGrpId )
                .build();
        return cBizCommonCodeMstMapper.countByCommCdGrpId(cSrchCommonCodeDTO);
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
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .srchCommCd(pCommCd)
                .build();
        return cBizCommonCodeDtlMapper.countByCommCd(cSrchCommonCodeDTO);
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
        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .srchCommCdDtlUuid(pCommCdDtlUuid)
                .srchCommCd(pCommCd)
                .build();
        return cBizCommonCodeDtlMapper.countByCommCd(cSrchCommonCodeDTO);
    }

    /**
     * 공통코드마스터 등록 처리
     * @param registId
     * @param bizCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    @Override
    public boolean executeCommonCodeMstInsert(String registId, BizCommonCodeMstDTO bizCommonCodeMstDTO) throws Exception {
        try {
            bizCommonCodeMstDTO.setRegistId(registId);
            cBizCommonCodeMstMapper.insertCommCdMst( bizCommonCodeMstDTO );
        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
    }

    /**
     * 공통코드마스터 수정 처리
     * @param registId
     * @param bizCommonCodeMstDTO
     * @return
     * @throws Exception
     */
    @Override
    public boolean executeCommonCodeMstUpdate(String registId, BizCommonCodeMstDTO bizCommonCodeMstDTO) throws Exception {
        try {
            bizCommonCodeMstDTO.setRegistId(registId);
            cBizCommonCodeMstMapper.updateCommCdMst( bizCommonCodeMstDTO );
        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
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
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeDtlDTO> getCommonCodeList( SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception {
        return cBizCommonCodeDtlMapper.findList(cSrchCommonCodeDTO);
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

        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO.builder()
                .srchCommCdGrpUuid( rsBizCommonCodeMstDTO.getCommCdGrpUuid() )
                .build();

        return this.getCommonCodeList(cSrchCommonCodeDTO);
    }

    /**
     * 공통 코드 상세 정보 조회
     * @param pCommCdGrpUuid : 공통코드그룹코드고유ID
     * @param pCommCdDtlUuid :	공통코드상세고유ID
     * @throws Exception
     */
    @Override
    public BizCommonCodeDtlDTO getCommonCodeDetail( String pCommCdGrpUuid, String pCommCdDtlUuid ) throws Exception {

        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO
                .builder()
                .srchCommCdGrpUuid(pCommCdGrpUuid)
                .srchCommCdDtlUuid(pCommCdDtlUuid)
                .build();

        return cBizCommonCodeDtlMapper.findOne(cSrchCommonCodeDTO);
    }

    @Override
    public boolean executeCommonCodeDtlInsert(String registId, BizCommonCodeDtlDTO pBizCommonCodeDtlDTO) throws Exception {
        try {
            pBizCommonCodeDtlDTO.setRegistId(registId);
            cBizCommonCodeDtlMapper.insertCommCdDtl( pBizCommonCodeDtlDTO );
        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
    }

    @Override
    public boolean executeCommonCodeDtlUpdate(String registId, BizCommonCodeDtlDTO pBizCommonCodeDtlDTO) throws Exception {
        try {
            pBizCommonCodeDtlDTO.setRegistId(registId);
            cBizCommonCodeDtlMapper.updateCommCdDtl( pBizCommonCodeDtlDTO );
        }catch (Exception e) {
            log.error( e.getLocalizedMessage(),e);
            return false;
        }
        return true;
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
