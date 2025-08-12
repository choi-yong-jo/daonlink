package com.ssg.pjt.biz.common.commonCode.mapper;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCommonCodeMstMapper {

    /**
     * 공통코드그룹id 로 공통코드마스터 정보 조회
     * @param pSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    BizCommonCodeMstDTO findOne( SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통코드그룹코드 목록 조회
     * @param pSrchCommonCodeDTO : 공통코드조회 DTO
     * @return
     * @throws Exception
     */
    List<BizCommonCodeMstDTO> findCommonCodeGrpList(SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    int countByCommCdGrpId(SrchCommonCodeDTO pSrchCommonCodeDTO ) throws Exception;

    /**
     * 공통 코드 그룹 등록 처리
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */

    void insertCommCdMst( BizCommonCodeMstDTO pBizCommonCodeMstDTO ) throws Exception;
    /**
     * 공통 코드 그룹 수정 처리
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */

    void updateCommCdMst( BizCommonCodeMstDTO pBizCommonCodeMstDTO ) throws Exception;
    /**
     * 공통 코드 그룹 수정 처리
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */
    void updateCommonCodeGrp( BizCommonCodeMstDTO pBizCommonCodeMstDTO ) throws Exception;

    /**
     * 공통 코드 그룹 삭제 처리
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */
    void removeOne( BizCommonCodeMstDTO pBizCommonCodeMstDTO ) throws Exception;
    /**
     * 공통 코드 그룹 삭제 처리
     * @param pBizCommonCodeMstDTO
     * @throws Exception
     */
    void deleteOne( BizCommonCodeMstDTO pBizCommonCodeMstDTO ) throws Exception;
    /**
     * 공통코드그룹코드 Count 조회
     * @param pCommCdGrpCd : 공통코드그룹코드
     * @return
     * @throws Exception
     */
    int selectCommonCodeGrpCdCnt( String pCommCdGrpCd ) throws Exception;

}
