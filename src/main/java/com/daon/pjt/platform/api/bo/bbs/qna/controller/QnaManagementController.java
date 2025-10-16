package com.daon.pjt.platform.api.bo.bbs.faq.controller;

import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResSaveNoticeDTO;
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
 * 게시판관리 > FAQ 화면용 api Controller
 *
 * @author 김예림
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
@RestController(value = "BackOfficeApiFaqController")
@RequestMapping(value = "/api/faqMng")
public class FaqManagementController {

    /**
     * 게시판관리 > FAQ관리 > 조회
     * FAQ관리 목록 조회
     * @param cReqFaqListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFaqManageList")
    @Operation(summary = "FAQ 조회", description = "")
    public ResFaqListDTO getFaqManageList(@Valid @RequestBody ReqFaqListDTO cReqFaqListDTO) throws Exception {
        return new ResFaqListDTO();
    }

    /**
     * 게시판관리 > FAQ관리 > 등록/수정
     * FAQ관리 등록/수정 처리
     * @param cReqSaveFaqDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "FAQ 등록 및 수정", description = "")
    @PostMapping(value = "/saveFaqMng")
    public ResSaveFaqDTO saveFaqMng(@Valid @RequestBody ReqSaveFaqDTO cReqSaveFaqDTO) throws Exception {
        return new ResSaveFaqDTO();
    }

    /**
     * 게시판관리 > FAQ관리 > 상세 조회
     * FAQ관리 상세 조회
     * @param cReqFaqDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFaqDetail")
    @Operation(summary = "FAQ 상세 조회", description = "")
    public ResFaqDetailDTO getFaqDetail(@Valid @RequestBody ReqFaqDetailDTO cReqFaqDetailDTO) throws Exception {
        return new ResFaqDetailDTO();
    }

    /**
     * 게시판관리 > FAQ관리 > 삭제
     * FAQ관리 삭제 처리
     * @param cReqRemoveFaqDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "FAQ 삭제", description = "")
    @PostMapping(value = "/removeFaq")
    public ResRemoveFaqDTO removeFaq(@Valid @RequestBody ReqRemoveFaqDTO cReqRemoveFaqDTO) throws Exception {
        return new ResRemoveFaqDTO();
    }

}