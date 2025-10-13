package com.daon.pjt.biz.common.admin.mapper;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.daon.pjt.core.config.exception.BizServiceException;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizAdminMapper {

    /**
     * 관리자 정보 조회
     * @param srchBizAdminDTO
     * @return
     * @throws BizServiceException
     */
    BizAdminDTO findOne(SrchBizAdminDTO srchBizAdminDTO) throws BizServiceException;

    /**
     * 관리자 정보 등록
     * @param bizAdminDTO
     * @throws BizServiceException
     */
    void insert(BizAdminDTO bizAdminDTO) throws BizServiceException;

    /**
     * 관리자 정보 수정
     * @param bizAdminDTO
     * @throws BizServiceException
     */
    void update(BizAdminDTO bizAdminDTO) throws BizServiceException;

    /**
     * 관리자 정보 삭제
     * @param bizAdminDTO
     * @throws BizServiceException
     */
    void remove(BizAdminDTO bizAdminDTO) throws BizServiceException;

    /**
     * 관리자 정보 삭제
     * @param bizAdminDTO
     * @throws BizServiceException
     */
    void delete(BizAdminDTO bizAdminDTO) throws BizServiceException;

    /**
     * 관리자 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws BizServiceException
     */
    List<BizAdminDTO> findList(SrchBizAdminDTO pSrchBizAdminDTO) throws BizServiceException;

}
