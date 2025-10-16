package com.daon.pjt.platform.api.bo.bbs.notice.controller;

import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResRemoveNoticeDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * NoticeManagementController.java
 * 게시판관리 > 공지사항 화면용 api Controller
 *
 * @author 황인휘
 * @since 2025-10-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성 - Sample 코드
 * </pre>
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiNoticeController")
@RequestMapping(value = "/api/noticeMng")
public class NoticeManagementController {

    /**
     * 게시판관리 > 공지사항 > 조회
     * 업체 목록 조회
     * @param cReqNoticeListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getNoticeManageList")
    @Operation(summary = "공지사항 조회", description = "")
    public ResNoticeListDTO getNoticeManageList(@Valid @RequestBody ReqNoticeListDTO cReqNoticeListDTO) throws Exception {
        return new ResNoticeListDTO();
    }

    /**
     * 게시판관리 > 공지사항 > 등록/수정
     * 업체 등록/수정 처리
     * @param cReqSaveNoticeDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "공지사항 등록 및 수정", description = "")
    @PostMapping(value = "/saveNoticeMng")
    public ResSaveNoticeDTO saveNoticeMng(@Valid @RequestBody ReqSaveNoticeDTO cReqSaveNoticeDTO) throws Exception {
        return new ResSaveNoticeDTO();
    }

    /**
     * 게시판관리 > 공지사항 > 상세 조회
     * 업체 상세 조회
     * @param cReqNoticeDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getNoticeDetail")
    @Operation(summary = "공지사항 상세 조회", description = "공지사항 상세 조회")
    public ResNoticeDetailDTO getNoticeDetail(@Valid @RequestBody ReqNoticeDetailDTO cReqNoticeDetailDTO) throws Exception {
        return new ResNoticeDetailDTO();
    }

    /**
     * 게시판관리 > 공지사항 > 삭제
     * 공지사항 삭제 처리
     * @param cReqRemoveNoticeDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 메뉴 매핑 저장 처리", description = "관리자 권한 그룹 메뉴 매핑 저장 처리")
    @PostMapping(value = "/removeNotice")
    public ResRemoveNoticeDTO removeNotice(@Valid @RequestBody ReqRemoveNoticeDTO cReqRemoveNoticeDTO) throws Exception {
        return new ResRemoveNoticeDTO();
    }

}