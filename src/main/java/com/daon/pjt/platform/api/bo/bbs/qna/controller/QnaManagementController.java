package com.daon.pjt.platform.api.bo.bbs.qna.controller;

import com.daon.pjt.platform.api.bo.bbs.qna.dto.req.*;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.res.*;
import com.daon.pjt.platform.api.bo.bbs.qna.service.QnaService;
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
 * QnaManagementController.java
 * 게시판관리 > Q&A 화면용 api Controller
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성 - Sample 코드
 *   2025-10-20	강석원			비즈니스 로직 추가
 * </pre>
 * @since 2025-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiQnaController")
@RequestMapping(value = "/api/qnaMng")
public class QnaManagementController {

    private final QnaService qnaService;

    /**
     * 게시판관리 > Q&A > 조회
     * Q&A 목록 조회
     *
     * @param reqQnaListDTO
     * @return
     */
    @PostMapping(value = "/getQnaManageList")
    @Operation(summary = "Qna 조회")
    public ResQnaListDTO getQnaManageList(@Valid @RequestBody ReqQnaListDTO reqQnaListDTO) {
        return qnaService.getQnaManageList(reqQnaListDTO);
    }

    /**
     * 게시판관리 > Q&A > 상세 조회
     * Q&A 상세 조회
     *
     * @param reqQnaDetailDTO
     * @return
     */
    @PostMapping(value = "/getQnaDetail")
    @Operation(summary = "Qna 상세 조회")
    public ResQnaDetailDTO getQnaDetail(@Valid @RequestBody ReqQnaDetailDTO reqQnaDetailDTO) {
        return qnaService.getQnaDetail(reqQnaDetailDTO);
    }

    /**
     * 게시판관리 > Q&A > 질문 저장
     * Q&A 등록 처리
     *
     * @param reqSaveQnaDTO
     * @return
     */
    @Operation(summary = "Qna 저장")
    @PostMapping(value = "/saveQnaMng")
    public ResSaveQnaDTO saveQnaMng(@Valid @RequestBody ReqSaveQnaDTO reqSaveQnaDTO,
                                    HttpServletRequest request) throws Exception {
        return qnaService.saveQnaMng(reqSaveQnaDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 게시판관리 > Q&A > 답변 저장
     * Q&A 답글 등록 처리
     *
     * @param reqSaveQnaAnswerDTO
     * @return
     */
    @Operation(summary = "Qna 저장")
    @PostMapping(value = "/saveQnaAnswerMng")
    public ResSaveQnaAnswerDTO saveQnaAnswerMng(@Valid @RequestBody ReqSaveQnaAnswerDTO reqSaveQnaAnswerDTO,
                                                HttpServletRequest request) throws Exception {
        return qnaService.saveQnaAnswerMng(reqSaveQnaAnswerDTO, getAdminUuidFromRequestHeader(request));
    }

    /**
     * 게시판관리 > Q&A > 삭제
     * Q&A 삭제 처리
     *
     * @param reqRemoveQnaDTO
     * @return
     */
    @Operation(summary = "Qna 삭제")
    @PostMapping(value = "/removeQna")
    public ResRemoveQnaDTO removeQna(@Valid @RequestBody ReqRemoveQnaDTO reqRemoveQnaDTO,
                                     HttpServletRequest request) throws Exception {
        return qnaService.removeQna(reqRemoveQnaDTO, getAdminUuidFromRequestHeader(request));
    }

}
