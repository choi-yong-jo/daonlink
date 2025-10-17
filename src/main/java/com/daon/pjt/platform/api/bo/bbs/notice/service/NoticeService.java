package com.daon.pjt.platform.api.bo.bbs.notice.service;

import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResSaveNoticeDTO;
import jakarta.validation.Valid;

/**
 * 게시판 service
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	강석원				최초 작성
 * </pre>
 * @since 2025-10-16
 */
public interface NoticeService {

    /**
     * 게시판관리 > 공지사항 > 조회
     * 공지사항 목록 조회
     *
     * @param reqNoticeListDTO
     * @return
     */
    ResNoticeListDTO getNoticeManageList(@Valid ReqNoticeListDTO reqNoticeListDTO);

    /**
     * 게시판관리 > 공지사항 > 상세 조회
     * 공지사항 상세 조회
     *
     * @param reqNoticeDetailDTO
     * @return
     */
    ResNoticeDetailDTO getNoticeDetail(@Valid ReqNoticeDetailDTO reqNoticeDetailDTO);

    /**
     * 게시판관리 > 공지사항 > 등록/수정
     * 공지사항 등록/수정 처리
     *
     * @param reqSaveNoticeDTO
     * @param modrUuid
     * @return
     */
    ResSaveNoticeDTO saveNoticeMng(@Valid ReqSaveNoticeDTO reqSaveNoticeDTO, String modrUuid);

    /**
     * 게시판관리 > 공지사항 > 삭제
     * 공지사항 삭제 처리
     *
     * @param reqRemoveNoticeDTO
     * @param modrUuid
     * @return
     */
    ResRemoveNoticeDTO removeNotice(@Valid ReqRemoveNoticeDTO reqRemoveNoticeDTO, String modrUuid);
}
