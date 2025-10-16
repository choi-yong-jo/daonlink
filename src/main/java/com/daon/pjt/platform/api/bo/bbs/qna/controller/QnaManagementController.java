package com.daon.pjt.platform.api.bo.bbs.qna.controller;

import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.req.*;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.res.*;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * QnaManagementController.java
 * 게시판관리 > Q&A 화면용 api Controller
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
@RestController(value = "BackOfficeApiQnaController")
@RequestMapping(value = "/api/qnaMng")
public class QnaManagementController {

    /**
     * 게시판관리 > Q&A > 조회
     * Q&A 목록 조회
     * @param cReqQnaListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getQnaManageList")
    @Operation(summary = "Qna 조회", description = "")
    public ResQnaListDTO getQnaManageList(@Valid @RequestBody ReqQnaListDTO cReqQnaListDTO) throws Exception {
        return new ResQnaListDTO();
    }

    /**
     * 게시판관리 > Q&A > 등록
     * Q&A 등록 처리
     * @param cReqSaveQnaDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "Qna 등록", description = "")
    @PostMapping(value = "/saveQnaMng")
    public ResSaveQnaDTO saveQnaMng(@Valid @RequestBody ReqSaveQnaDTO cReqSaveQnaDTO) throws Exception {
        return new ResSaveQnaDTO();
    }

    /**
     * 게시판관리 > Q&A > 답글등록
     * Q&A 답글 등록 처리
     * @param cReqSaveQnaReplyDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "Qna 등록", description = "")
    @PostMapping(value = "/saveQnaReplyMng")
    public ResSaveQnaReplyDTO saveQnaReplyMng(@Valid @RequestBody ReqSaveQnaReplyDTO cReqSaveQnaReplyDTO) throws Exception {
        return new ResSaveQnaReplyDTO();
    }

    /**
     * 게시판관리 > Q&A > 상세 조회
     * Q&A 상세 조회
     * @param cReqQnaDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFaqDetail")
    @Operation(summary = "Qna 상세 조회", description = "")
    public ResQnaDetailDTO getQnaDetail(@Valid @RequestBody ReqQnaDetailDTO cReqQnaDetailDTO) throws Exception {
        return new ResQnaDetailDTO();
    }

    /**
     * 게시판관리 > Q&A > 삭제
     * Q&A 삭제 처리
     * @param cReqRemoveQnaDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "Qna 삭제", description = "")
    @PostMapping(value = "/removeQna")
    public ResRemoveQnaDTO removeQna(@Valid @RequestBody ReqRemoveQnaDTO cReqRemoveQnaDTO) throws Exception {
        return new ResRemoveQnaDTO();
    }

}