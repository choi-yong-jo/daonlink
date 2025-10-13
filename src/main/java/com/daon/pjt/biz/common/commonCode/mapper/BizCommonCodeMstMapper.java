package com.daon.pjt.biz.common.commonCode.mapper;

import com.daon.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.daon.pjt.biz.common.commonCode.dto.BizSrchCommonCodeDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCommonCodeMstMapper {

    /**
     * 공통코드그룹id 로 공통코드마스터 정보 조회
     * @param pBizSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    BizCommonCodeMstDTO findOne( BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception;

    /**
     * 공통코드그룹코드 목록 조회
     * @param pBizSrchCommonCodeDTO : 공통코드조회 DTO
     * @return
     * @throws Exception
     */
    List<BizCommonCodeMstDTO> findCommonCodeGrpList(BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception;

    /**
     * 공통코드그룹ID중복 count 조회
     * @param pBizSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    int countByCommCdGrpId(BizSrchCommonCodeDTO pBizSrchCommonCodeDTO) throws Exception;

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
