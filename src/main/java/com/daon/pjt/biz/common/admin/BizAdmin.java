package com.daon.pjt.biz.common.admin;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import com.daon.pjt.core.config.exception.BizServiceException;

import java.util.List;

public interface BizAdmin {
    /**
     * 관리자 정보 조회
     *
     * @param pAdminMstUUID : 관리자고유ID
     * @return
     * @throws Exception
     */
    BizAdminDTO findOneByAdminMstUUID(String pAdminMstUUID) throws Exception;


    /**
     * 관리자 정보 조회
     *
     * @param pAdminLoginId : 관리자ID
     * @param pAdminPwd     : 관리자PW
     * @return
     * @throws Exception
     */
    BizAdminDTO findOne(String pAdminLoginId, String pAdminPwd) throws Exception;

    /**
     * 관리자 ID로 간리자 정보 조회
     *
     * @param pAdminLoginId : 관리자고유ID
     * @return BizAdminDTO
     * @throws Exception
     */
    BizAdminDTO findOneByLoginId(String pAdminLoginId) throws Exception;

    /**
     * 관리자 목록 조회
     *
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminDTO> findList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 게시글 건수 조회
     *
     * @param srchBizAdminDTO
     * @return
     */
    Integer count(SrchBizAdminDTO srchBizAdminDTO);

    /**
     * 관리자 등록/수정 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    void executeSaveAdmin(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException;

    /**
     * 관리자 비밀번호 수정 처리
     *
     * @param pRegistId
     * @param adminUuid
     * @param curAdminPw
     * @param newAdminPw
     * @return
     * @throws Exception
     */
    void executeModifyAdminPw(String pRegistId, String adminUuid, String curAdminPw, String newAdminPw) throws BizServiceException;

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pAdminUuidList
     * @return
     * @throws Exception
     */
    void executeRemoveAdmin(String pRegistId, List<String> pAdminUuidList) throws BizServiceException;

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    void remove(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException;

    /**
     * 관리자 삭제 처리
     *
     * @param pRegistId
     * @param pBizAdminDTO
     * @return
     * @throws Exception
     */
    void delete(String pRegistId, BizAdminDTO pBizAdminDTO) throws BizServiceException;
}
