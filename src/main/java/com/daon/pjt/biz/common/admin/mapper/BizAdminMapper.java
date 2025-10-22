package com.daon.pjt.biz.common.admin.mapper;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import com.daon.pjt.core.config.exception.BizServiceException;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
/**
 * BizAdminMapper.java Class
 * 관리자 관리 관련 Mapper
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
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
     * 게시글 건수 조회
     *
     * @param srchBizAdminDTO
     * @return
     */
    Integer count(SrchBizAdminDTO srchBizAdminDTO);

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
