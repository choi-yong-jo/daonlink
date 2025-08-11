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



    //
//    /**
//     * 공통 코드 그룹 등록
//     * @param cBizCommonCodeMstDTO
//     * @throws Exception
//     */
//
//    private void createCommonCodeGrp(BizCommonCodeMstDTO cBizCommonCodeMstDTO) throws Exception {
//        cBizCommonCodeMstMapper.insertCommonCodeGrp(cBizCommonCodeMstDTO);
//    }
//
//    /**
//     * 공통 코드 그룹 수정
//     * @param cBizCommonCodeMstDTO
//     * @throws Exception
//     */
//    private void modifyCommonCodeGrp(BizCommonCodeMstDTO cBizCommonCodeMstDTO) throws Exception {
//        cBizCommonCodeMstMapper.updateCommonCodeGrp(cBizCommonCodeMstDTO);
//    }
//
//    /**
//     * 공통 코드 삭제
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @throws Exception
//     */
//    private void removeCommonCodeGrp( String pCommCdGrpId) throws Exception {
//
//        CommonCodeGrpDTO cCommonCodeGrpDTO = CommonCodeGrpDTO.builder()
//                .commCdGrpId(pCommCdGrpId)
//                .build();
//
//        cBizCommonCodeMstMapper.deleteCommonCodeGrp( cCommonCodeGrpDTO );
//    }
//
//    /**
//     * 공통코드그룹코드 Count 조회
//     * 공통코드그룹코드 중복검사용
//     * 중복된 공통코드그룹코드가 있을경우 0이상 조회
//     * @param pCommCdGrpCd : 공통코드그룹코드
//     * @return int
//     * @throws Exception
//     */
//    private int getCommonCodeGrpCdCnt(String pCommCdGrpCd) throws Exception {
//
//        if( StringUtils.isNull( pCommCdGrpCd ) )
//            throw new ValidationCheckException(ResultCode.E9100, "공통코드그룹코드 값이 없습니다.");
//
//        return cBizCommonCodeMstMapper.selectCommonCodeGrpCdCnt( pCommCdGrpCd );
//    }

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
     * @param sSrchCommCdGrpId 공통코드그룹ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizCommonCodeDtlDTO> getCommonCodeList( String sSrchCommCdGrpId ) throws Exception {

        if( StringUtils.isNull( sSrchCommCdGrpId ) )
            throw new ValidationCheckException(ResultCode.E9100, "공통코드그룹코드 값이 없습니다.");

        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO
                .builder()
                .srchCommCdGrpId( sSrchCommCdGrpId )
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

    //
//    /**
//     * Query 조건 유효성 검사
//     * @param pParams1 : 공통코드그룹코드
//     * @param pParams2 : 공통코드
//     * @return
//     * @throws Exception
//     */
//    private boolean isValidateSearchParams(  String pParams1, String pParams2 ) throws Exception
//    {
//        // init Parameter 둘다 null  인경우 false 둘중 하나라도 값이 있는경우 true
//        if( StringUtils.isNotNull(pParams1) || StringUtils.isNotNull(pParams2) ) return true;
//        return false;
//    }
//
//    /**
//     * 공통 코드 등록
//     * @param pCommonCodeDTO
//     * @throws Exception
//     */
//    private void createCommonCode(CommonCodeDTO pCommonCodeDTO) throws Exception {
//        cCommonCodeMapper.insertCommonCode(pCommonCodeDTO);
//    }
//
//    /**
//     * 공통 코드 수정
//     * @param pCommonCodeDTO
//     * @throws Exception
//     */
//    private void modifyCommonCode(CommonCodeDTO pCommonCodeDTO) throws Exception {
//        cCommonCodeMapper.updateCommonCode(pCommonCodeDTO);
//    }
//
//    /**
//     * 공통 코드 삭제
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @param pCommCdGrpId : 공통코드ID
//     * @throws Exception
//     */
//    private void removeCommonCode( String pCommCdGrpId, String pCommCdId ) throws Exception {
//
//        // 공통코드그룹ID
//        if( StringUtils.isNull(pCommCdGrpId) )
//            throw new ValidationCheckException(ResultCode.E9100, "공통코드그룹ID값이 없습니다.");
//
////        CommonCodeDTO cCommonCodeDTO = CommonCodeDTO.builder()
//////                .commCdGrpId(pCommCdGrpId)
//////                .commCdId(pCommCdId)
////                .build();
//
////        cCommonCodeMapper.deleteCommonCode( cCommonCodeDTO );
//    }
//
//    /**
//     * 공통코드ID Count 조회
//     * 공통코드 중복검사용
//     * 중복된 공통코드가 있을경우 0이상 조회
//     * @param pCommCdGrpCd : 공통코드그룹코드
//     * @param pCommCdId : 공통코드ID
//     * @param pCommCd : 공통코드
//     * @return
//     * @throws Exception
//     */
//    private int getCommonCodeCnt(String pCommCdGrpCd, String pCommCdId, String pCommCd ) throws Exception {
//        SrchCommonCodeDTO cSrchCommonCodeDTO = SrchCommonCodeDTO
//                .builder()
//                .srchCommCdGrpCd(pCommCdGrpCd)
//                .srchCommCdId(pCommCdId)
//                .srchCommCd(pCommCd)
//                .build();
//
//        return 0;
////        return cCommonCodeMapper.selectCommonCodeCnt( cSrchCommonCodeDTO );
//    }
//
//
//
//    /**
//     * 공통코드 저장데이터 유효성검사
//     * @param pAdminId : 관리자ID
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @param pCommCdGrpCd : 공통코드그룹코드
//     * @param pAlCommCdList : 공통코드저장데이터
//     * @throws Exception
//     */
//    @Override
//    public void validationSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pAlCommCdList ) throws Exception
//    {
//        // 공통코드그룹ID 유효성검사
//        if( StringUtils.isNull( pCommCdGrpId ) )
//            throw new ValidationCheckException( ResultCode.E9100, "공통코드그룹ID 값이 없습니다." );
//
//        // 공통코드그룹코드 유효성검사
//        if( StringUtils.isNull( pCommCdGrpCd ) )
//            throw new ValidationCheckException( ResultCode.E9100, "공통코드그룹코드 값이 없습니다." );
//
//        // 공통코드목록 유효성검사
//        if( pAlCommCdList == null || pAlCommCdList.size() == 0 )
//            throw new ValidationCheckException( ResultCode.E9100, "공통코드정보가 없습니다." );
//
//        for( Map<String, Object> mMap : pAlCommCdList )
//        {
//            String sCommCdId = StringUtils.toStr( mMap.get("commCdId") );
//            String sCommCd = StringUtils.toStr( mMap.get("commCd") );
//            String sCommCdNm = StringUtils.toStr( mMap.get("commCdNm") );
//
//            // 공통코드 유효성검사
//            if( StringUtils.isNull( sCommCd ) )
//                throw new ValidationCheckException( ResultCode.E9100, "공통코드 값이 없습니다." );
//
//            // 공통코드 유효성검사
//            if( StringUtils.isNull( sCommCdNm ) )
//                throw new ValidationCheckException( ResultCode.E9100, "공통코드명 값이 없습니다." );
//
//            /**
//             * 공통코드 ID가 없는 경우 등록 처리 있을 경우 수정 처리 진행한다.
//             */
//            if( StringUtils.isNull( sCommCdId ) )
//            {
//                // 공통코드 중복검사
//                if( this.getCommonCodeCnt( pCommCdGrpCd, "", sCommCd ) > 0 )
//                    throw new ValidationCheckException( ResultCode.E9100, "중복된 공통코드값이 있습니다." );
//            }
//            else
//            {
//                // 공통코드ID 검사
//                // 정상적인 공통코드ID가 아닐경우 return false
//                if( this.getCommonCodeCnt( pCommCdGrpCd, sCommCdId, sCommCd ) == 0 )
//                    throw new ValidationCheckException( ResultCode.E9100, "기 등록된 공통코드가 없습니다." );
//            }
//        }
//    }
//
//    /**
//     * 공통코드 저장 데이터 생성
//     * @param pAdminId : 관리자ID
//     * @param pCommCdGrpId : 공통코드그룹ID
//     * @param pCommCdGrpCd : 공통코드그룹CD
//     * @param pAlCommCdList : 공통코드목록
//     * @return
//     * @throws Exception
//     */
//    @Override
//    public List<CommonCodeDTO> makeSaveCommonCodeData( String pAdminId, String pCommCdGrpId, String pCommCdGrpCd, List<Map<String, Object>> pCommCdList ) throws Exception
//    {
//
//        List<CommonCodeDTO> alCommonCodeDTO = new ArrayList<>();
//        for( Map<String, Object> mMap : pCommCdList )
//        {
//            String sInitStatus = StringUtils.toStr( mMap.get("initStatus") );
//            String sCommCdId = StringUtils.toStr( mMap.get("commCdId") );
//            String sCommCd = StringUtils.toStr( mMap.get("commCd") );
//            String sCommCdNm = StringUtils.toStr( mMap.get("commCdNm") );
//            String sCommCdDesc = StringUtils.toStr( mMap.get("commCdDesc") );
//            String sEtc1 = StringUtils.toStr( mMap.get("etc1") );
//            String sEtc2 = StringUtils.toStr( mMap.get("etc2") );
//            String sEtc3 = StringUtils.toStr( mMap.get("etc3") );
//            String sEtc4 = StringUtils.toStr( mMap.get("etc4") );
//            String sEtc5 = StringUtils.toStr( mMap.get("etc5") );
//            String sEtc6 = StringUtils.toStr( mMap.get("etc6") );
//            String sEtc7 = StringUtils.toStr( mMap.get("etc7") );
//            String sEtc8 = StringUtils.toStr( mMap.get("etc8") );
//            String sEtc9 = StringUtils.toStr( mMap.get("etc9") );
//            String sEtc10 = StringUtils.toStr( mMap.get("etc10") );
//            String sSortKey = StringUtils.toStr( mMap.get("sortKey") );
//            String sUseYn = StringUtils.toStr( mMap.get("useYn") );
//
////            CommonCodeDTO cCommonCodeDTO = CommonCodeDTO
////                    .builder()
//////                    .initStatus(sInitStatus)
////                    .commCdGrpId(pCommCdGrpId)
////                    .commCdGrpCd(pCommCdGrpCd)
////                    .commCdId(sCommCdId)
////                    .commCd(sCommCd)
////                    .commCdNm(sCommCdNm)
////                    .commCdDesc(sCommCdDesc)
////                    .etc1(sEtc1)
////                    .etc2(sEtc2)
////                    .etc3(sEtc3)
////                    .etc4(sEtc4)
////                    .etc5(sEtc5)
////                    .etc6(sEtc6)
////                    .etc7(sEtc7)
////                    .etc8(sEtc8)
////                    .etc9(sEtc9)
////                    .etc10(sEtc10)
////                    .sortKey(sSortKey)
////                    .useYn(sUseYn)
////                    .adminId(pAdminId)	// 관리자ID
////                    .build();
//
////            alCommonCodeDTO.add(cCommonCodeDTO);
//        }
//
//        return alCommonCodeDTO;
//    }
//
//    @Override
//    public boolean executeSaveCommonCodeProc(List<BizCommonCodeDtlDTO> pAlCommonCodeDTO) throws Exception {
//        return false;
//    }
//
//    /**
//     * 공통코드 등록/수정/삭제 처리
//     * @param pAlCommonCodeDTO : 공통코드 처리 대상 데이터
//     * @return
//     * @throws Exception
//     */
//    @Override
//    public boolean executeSaveCommonCodeProc( List<CommonCodeDTO> pAlCommonCodeDTO ) throws Exception
//    {
////        if( pAlCommonCodeDTO.size() > 0 )
////        {
////            for( CommonCodeDTO cCommonCodeDTO : pAlCommonCodeDTO )
////            {
////                /**
////                * 공통코드ID가 Null 혹은 공백인경우 등록처리 진행, 존재 할 경우 수정 처리 진행
////                */
////                if( InitStatus.INSERT.equals( cCommonCodeDTO.getInitStatus() ) )
////                {
////                    /**
////                    * 등록 처리
////                    */
////                    this.createCommonCode(cCommonCodeDTO);
////
////                }
////                else if( InitStatus.UPDATE.equals( cCommonCodeDTO.getInitStatus() ) )
////                {
////                    /**
////                    * 수정 처리
////                    */
////                    this.modifyCommonCode(cCommonCodeDTO);
////
////                }
////                else if( InitStatus.DELETE.equals( cCommonCodeDTO.getInitStatus() ) )
////                {
////                    /**
////                    * 삭제 처리
////                    * 공통코드그룹ID, 공통코드ID
////                    */
////                    this.removeCommonCode(cCommonCodeDTO.getCommCdGrpId(), cCommonCodeDTO.getCommCdId());
////                }
////            }
////        }
//
//        return true;
//    }
//
//    /**
//     * 공통코드그룹 저장데이터 유효성검사
//     * @param pAdminId : 관리자ID
//     * @throws Exception
//     */
//    @Override
//    public void validationSaveCommonCodeGrpData( Map<String, Object> pMap ) throws Exception {
//
//        // 공통코드그룹ID
//        String sCommCdGrpId = StringUtils.toStr( pMap.get("commCdGrpId") );
//        // 공통코드그룹코드
//        String sCommCdGrpCd = StringUtils.toStr( pMap.get("commCdGrpCd") );
//        // 공통코드그룹명
//        String sCommCdGrpNm = StringUtils.toStr( pMap.get("commCdGrpNm") );
//
//        // 공통코드그룹코드 유효성검사
//        if( StringUtils.isNull( sCommCdGrpCd ) )
//            throw new ValidationCheckException( ResultCode.E9100, "공통코드그룹코드 값이 없습니다." );
//
//        // 공통코드그룹코드명 유효성검사
//        if( StringUtils.isNull( sCommCdGrpNm ) )
//            throw new ValidationCheckException( ResultCode.E9100, "공통코드그룹코드명 값이 없습니다.");
//
//        // 공통코드그룹ID가 없을 경우
//        if( StringUtils.isNull( sCommCdGrpId ) )
//        {
//            // 공통코드그룹코드 중복검사 ( 등록 )
//            if( this.getCommonCodeGrpCdCnt( sCommCdGrpId ) > 0 )
//                throw new ValidationCheckException( ResultCode.E9100, "중복된 공통코드그룹코드값이 있습니다." );
//        }
//        else
//        {
//            // 공통코드그룹코드 존재여부 확인 ( 수정/삭제 )
//            if( this.getCommonCodeGrpCdCnt( sCommCdGrpId ) == 0 )
//                throw new ValidationCheckException( ResultCode.E9100, "기 등록된 공통코드그룹 정보가 없습니다." );
//        }
//
//    }
//
//    /**
//     * 공통코드그룹 데이터 생성
//     * @param pAdminId : 관리자ID
//     * @param pMap : 공통코드그룹정보
//     * @return
//     * @throws Exception
//     */
//    @Override
//    public CommonCodeGrpDTO makeCommonCodeGrpSaveData(String pAdminId, Map<String, Object> pMap) throws Exception {
//
//        String sInitStatus = StringUtils.toStr( pMap.get("initStatus") );
//        String sCommCdGrpId = StringUtils.toStr( pMap.get("commCdGrpId") );
//        String sCommCdGrpCd = StringUtils.toStr( pMap.get("commCdGrpCd") );
//        String sCommCdGrpNm = StringUtils.toStr( pMap.get("commCdGrpNm") );
//        String sCommCdGrpDesc = StringUtils.toStr( pMap.get("commCdGrpDesc") );
//        String sEtc1 = StringUtils.toStr( pMap.get("etc1") );
//        String sEtc2 = StringUtils.toStr( pMap.get("etc2") );
//        String sEtc3 = StringUtils.toStr( pMap.get("etc3") );
//        String sEtc4 = StringUtils.toStr( pMap.get("etc4") );
//        String sEtc5 = StringUtils.toStr( pMap.get("etc5") );
//        String sEtc6 = StringUtils.toStr( pMap.get("etc6") );
//        String sEtc7 = StringUtils.toStr( pMap.get("etc7") );
//        String sEtc8 = StringUtils.toStr( pMap.get("etc8") );
//        String sEtc9 = StringUtils.toStr( pMap.get("etc9") );
//        String sEtc10 = StringUtils.toStr( pMap.get("etc10") );
//
//        return CommonCodeGrpDTO
//                .builder()
//                .initStatus(sInitStatus)
//                .commCdGrpId(sCommCdGrpId)
//                .commCdGrpCd(sCommCdGrpCd)
//                .commCdGrpNm(sCommCdGrpNm)
//                .commCdGrpDesc(sCommCdGrpDesc)
//                .etc1(sEtc1)
//                .etc2(sEtc2)
//                .etc3(sEtc3)
//                .etc4(sEtc4)
//                .etc5(sEtc5)
//                .etc6(sEtc6)
//                .etc7(sEtc7)
//                .etc8(sEtc8)
//                .etc9(sEtc9)
//                .etc10(sEtc10)
//                .adminId( pAdminId )
//                .build();
//    }
//
//    @Override
//    public boolean executeSaveCommonCodeGrpProc(BizCommonCodeMstDTO cBizCommonCodeMstDTO) throws Exception {
//        return false;
//    }
//
//    /**
//     * 공통코드그룹 데이터 생성
//     * @param pAdminId : 관리자ID
//     * @param pMap : 공통코드그룹정보
//     * @return
//     * @throws Exception
//     */
//    @Override
//    public boolean executeSaveCommonCodeGrpProc(CommonCodeGrpDTO pCommonCodeGrpDTO) throws Exception {
//
//        /**
//         * 공통코드 그룹 ID 값이 있는경우 수정 처리, 없는 경우에는 등록 처리 한다.
//         */
//        if( InitStatus.INSERT.equals( pCommonCodeGrpDTO.getInitStatus() ) )
//        {
//            // 공통코드그룹등록
//            this.createCommonCodeGrp( pCommonCodeGrpDTO );
//        }
//        else if( InitStatus.UPDATE.equals( pCommonCodeGrpDTO.getInitStatus() ) )
//        {
//            // 공통코드그룹수정
//            this.modifyCommonCodeGrp( pCommonCodeGrpDTO );
//
//            // 공통코드그룹 변경시 공통코드 테이블의 공통코드그룹코드 정보도 같이 변경 처리 진행
////            CommonCodeDTO cCommonCodeDTO = CommonCodeDTO.builder()
////                    .commCdGrpId( pCommonCodeGrpDTO.getCommCdGrpId() )
////                    .commCdGrpCd( pCommonCodeGrpDTO.getCommCdGrpCd() )
////                    .adminId( pCommonCodeGrpDTO.getAdminId() )
////                    .build();
//
//            // 공통코드변경
////            this.modifyCommonCode( cCommonCodeDTO );
//        }
//        else if( InitStatus.DELETE.equals( pCommonCodeGrpDTO.getInitStatus() ) )
//        {
//            String sCommCdGrpId = pCommonCodeGrpDTO.getCommCdGrpId();
//            // 공통코드그룹삭제
//            this.removeCommonCodeGrp( sCommCdGrpId );
//
//            // 공통코드그룹 하위 공통코드 전체 삭제
//            this.removeCommonCode( sCommCdGrpId, null);
//        }
//
//        return false;
//    }
}
