package com.daon.pjt.platform.api.bo.bbs.notice.controller;

import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.daon.pjt.core.utils.RequestUtils.getAdminUuidFromRequestHeader;

/**
 * NoticeManagementController.java
 * 게시판관리 > 공지사항 화면용 api Controller
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성 - Sample 코드
 * </pre>
 * @since 2025-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiNoticeController")
@RequestMapping(value = "/api/noticeMng")
public class NoticeManagementController {

    private final NoticeService noticeService;

    /**
     * 게시판관리 > 공지사항 > 조회
     * 공지사항 목록 조회
     *
     * @param reqNoticeListDTO
     * @return
     */
    @PostMapping(value = "/getNoticeManageList")
    @Operation(summary = "공지사항 목록 조회")
    public ResNoticeListDTO getNoticeManageList(@Valid @RequestBody ReqNoticeListDTO reqNoticeListDTO) {
        return noticeService.getNoticeManageList(reqNoticeListDTO);
    }

    /**
     * 게시판관리 > 공지사항 > 상세 조회
     * 공지사항 상세 조회
     *
     * @param reqNoticeDetailDTO
     * @return
     */
    @PostMapping(value = "/getNoticeDetail")
    @Operation(summary = "공지사항 상세 조회")
    public ResNoticeDetailDTO getNoticeDetail(@Valid @RequestBody ReqNoticeDetailDTO reqNoticeDetailDTO) {
        return noticeService.getNoticeDetail(reqNoticeDetailDTO);
    }

    /**
     * 게시판관리 > 공지사항 > 등록/수정
     * 공지사항 등록/수정 처리
     *
     * @param reqSaveNoticeDTO
     * @return
     */
    @Operation(summary = "공지사항 등록 및 수정")
    @PostMapping(value = "/saveNoticeMng")
    public ResSaveNoticeDTO saveNoticeMng(@Valid @RequestBody ReqSaveNoticeDTO reqSaveNoticeDTO,
                                          HttpServletRequest request) throws Exception {
        return noticeService.saveNoticeMng(reqSaveNoticeDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 게시판관리 > 공지사항 > 삭제
     * 공지사항 삭제 처리
     *
     * @param reqRemoveNoticeDTO
     * @return
     */
    @Operation(summary = "공지사항 삭제")
    @PostMapping(value = "/removeNotice")
    public ResRemoveNoticeDTO removeNotice(@Valid @RequestBody ReqRemoveNoticeDTO reqRemoveNoticeDTO,
                                           HttpServletRequest request) throws Exception {
        return noticeService.removeNotice(reqRemoveNoticeDTO, getAdminUuidFromRequestHeader(request));
    }
}
