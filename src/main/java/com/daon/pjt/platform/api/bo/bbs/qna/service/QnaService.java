package com.daon.pjt.platform.api.bo.bbs.qna.service;

import com.daon.pjt.platform.api.bo.bbs.qna.dto.req.*;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.res.*;
import jakarta.validation.Valid;

/**
 * QNA service
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-20	강석원				최초 작성
 * </pre>
 * @since 2025-10-20
 */
public interface QnaService {

    /**
     * 게시판관리 > QNA > 조회
     * QNA 목록 조회
     *
     * @param reqQnaListDTO
     * @return
     */
    ResQnaListDTO getQnaManageList(@Valid ReqQnaListDTO reqQnaListDTO);

    /**
     * 게시판관리 > QNA > 상세 조회
     * QNA 상세 조회
     *
     * @param reqQnaDetailDTO
     * @return
     */
    ResQnaDetailDTO getQnaDetail(@Valid ReqQnaDetailDTO reqQnaDetailDTO);

    /**
     * 게시판관리 > QNA > 질문 등록/수정
     * QNA 질문 등록/수정 처리
     *
     * @param reqSaveQnaDTO
     * @param modrUuid
     * @return
     */
    ResSaveQnaDTO saveQnaMng(@Valid ReqSaveQnaDTO reqSaveQnaDTO, String modrUuid);

    /**
     * 게시판관리 > QNA > 답변 등록/수정
     * QNA 답변 등록/수정 처리
     *
     * @param reqSaveQnaAnswerDTO
     * @param modrUuid
     * @return
     */
    ResSaveQnaAnswerDTO saveQnaAnswerMng(@Valid ReqSaveQnaAnswerDTO reqSaveQnaAnswerDTO, String modrUuid);

    /**
     * 게시판관리 > QNA > 삭제
     * QNA 삭제 처리
     *
     * @param reqRemoveQnaDTO
     * @param modrUuid
     * @return
     */
    ResRemoveQnaDTO removeQna(@Valid ReqRemoveQnaDTO reqRemoveQnaDTO, String modrUuid);
}
