package com.exam.pjt.platform.api.commoncode.service;

import java.util.Map;

/**
 * 공통코드 서비스
 *
 */
public interface CommonCodeService {

    /**
    * 공통 코드 그룹 정보 목록 조회
    * @param Map<String, Object> : Request Data
    * @return
    * @throws Exception
    */
    public Map<String, Object> getCommonCodeGrpList( Map<String, Object> pMap ) throws Exception;


    /**
     * 공통 코드 그룹 정보 저장
     * @param pAdminId : 관리자ID
     * @param Map<String, Object> : Request Data
     * @return
     * @throws Exception
     */
    public boolean saveCommonCodeGrpInfo( String pAdminId, Map<String, Object> pMap ) throws Exception;

    /**
     * 공통 코드 목록 조회
     * @param Map<String, Object> : Request Data
     * @return Map<String, Object> : 응답결과 Data
     * @throws Exception
     */
    public Map<String, Object> getCommonCodeList( Map<String, Object> pMap ) throws Exception;

    /**
     * 공통코드정보저장
     * @param pAdminId : 관리자ID
     * @param Map<String, Object> : Request Data
     * @return
     * @throws Exception
     */
    public boolean saveCommonCode( String pAdminId, Map<String, Object> pMap ) throws Exception;


}
