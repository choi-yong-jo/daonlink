package com.exam.pjt.platform.api.commoncode.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.ValidationCheckException;
import org.springframework.stereotype.Service;

import com.exam.pjt.biz.dto.CommonCodeDTO;
import com.exam.pjt.biz.dto.CommonCodeGrpDTO;
import com.exam.pjt.biz.dto.SrchCommonCodeDTO;
import com.exam.pjt.biz.service.BizCommonCode;
import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.core.utils.logs.LogUtils;
import com.exam.pjt.platform.api.commoncode.service.CommonCodeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 공통코드 서비스 Implement
 *
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class CommonCodeServiceImpl implements CommonCodeService {

    private final BizCommonCode cBizCommonCode;	// 공통코드 Biz Service

    /**
    * 공통 코드 그룹 정보 목록 조회
    * @param Map<String, Object> : Request Data
    * @return
    * @throws Exception
    */
    @Override
    public Map<String, Object> getCommonCodeGrpList( Map<String, Object> pMap ) throws Exception {

        String sOperation = LogUtils.getOperation(CommonCodeServiceImpl.class, "getCommonCodeGrpList");

        Map<String, Object> mResult = new HashMap<>();

        List<CommonCodeGrpDTO> alCommonCodeGrpDTO = cBizCommonCode.getCommonCodeGrpList( new SrchCommonCodeDTO() );

        mResult.put("commonCodeGrpList", alCommonCodeGrpDTO);

        return mResult;
    }


    /**
     * 공통 코드 그룹 정보 저장
     * @param pAdminId : 관리자ID
     * @param Map<String, Object> : Request Data
     * @return
     * @throws Exception
     */
    @Override
    public boolean saveCommonCodeGrpInfo( String pAdminId, Map<String, Object> pMap ) throws Exception {

        String sOperation = LogUtils.getOperation(CommonCodeServiceImpl.class, "saveCommonCodeGrpInfo");

        // 공통코드그룹 유효성검사
        cBizCommonCode.validationSaveCommonCodeGrpData(pMap);

        // 공통코드그룹 데이터 생성
        CommonCodeGrpDTO cCommonCodeGrpDTO = cBizCommonCode.makeCommonCodeGrpSaveData(pAdminId, pMap);

        // 공통코드그룹 등록/수정/삭제 처리 진행
        cBizCommonCode.executeSaveCommonCodeGrpProc( cCommonCodeGrpDTO );


        return true;
    }


    /**
     * 공통 코드 목록 조회
     * @param Map<String, Object>
     * @return
     * @throws Exception
     */
    @Override
    public Map<String, Object> getCommonCodeList( Map<String, Object> pMap ) throws Exception {
        Map<String, Object> mResult = new HashMap<>();

        String sCommCdGrpCd = ConvertUtils.toStr( pMap.get("commCdGrpCd") );

        // 공통코드그룹코드 유효성검사
        if( StringUtils.isNull( sCommCdGrpCd ) )
            throw new ValidationCheckException( ResultCode.E9100, "공통코드그룹코드 값이 없습니다." );

        List<CommonCodeDTO> alCommonCodeDTO = cBizCommonCode.getCommonCodeList( sCommCdGrpCd );

        mResult.put("commonCodeList", alCommonCodeDTO);

        return mResult;
    }

    /**
     * 공통코드정보저장
     * @param pAdminId : 관리자ID
     * @param Map<String, Object> : Request Data
     * @return
     * @throws Exception
     */
    @Override
    public boolean saveCommonCode(String pAdminId, Map<String, Object> pMap) throws Exception {

        // 공통코드그룹ID
        String sCommCdGrpId = ConvertUtils.toStr( pMap.get("commCdGrpId") );
        // 공통코드그룹코드
        String sCommCdGrpCd = ConvertUtils.toStr( pMap.get("commCdGrpCd") );
        // 공통코드목록
        List<Map<String, Object>> alCommCdList = ( List<Map<String, Object>> ) pMap.get("commCdList");

        // 공통코드 저장데이터 유효성검사
        cBizCommonCode.validationSaveCommonCodeData(pAdminId, sCommCdGrpId, sCommCdGrpCd, alCommCdList);

        // 공통코드 저장 데이터 생성
        List<CommonCodeDTO> alCommonCodeDTO = cBizCommonCode.makeSaveCommonCodeData(pAdminId, sCommCdGrpId, sCommCdGrpCd, alCommCdList);

        // 공통코드 등록/수정/삭제 처리
        cBizCommonCode.executeSaveCommonCodeProc( alCommonCodeDTO );

        return true;
    }





}
