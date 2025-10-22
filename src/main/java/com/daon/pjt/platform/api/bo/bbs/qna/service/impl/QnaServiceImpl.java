package com.daon.pjt.platform.api.bo.bbs.qna.service.impl;

import com.daon.pjt.biz.common.bbs.qna.BizQna;
import com.daon.pjt.biz.common.bbs.qna.dto.BizQnaDTO;
import com.daon.pjt.biz.common.bbs.qna.dto.BizSrchQnaDTO;
import com.daon.pjt.core.config.exception.BadRequestException;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.QnaDTO;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.QnaDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.req.*;
import com.daon.pjt.platform.api.bo.bbs.qna.dto.res.*;
import com.daon.pjt.platform.api.bo.bbs.qna.service.QnaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.daon.pjt.core.utils.StringUtils.isNotNull;

/**
 * FAQ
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
@Slf4j
@Service(value = "BackofficeQnaServiceImpl")
@RequiredArgsConstructor
public class QnaServiceImpl implements QnaService {

    private final BizQna bizQna;

    /**
     * 게시판관리 > QNA > 조회
     * QNA 목록 조회
     *
     * @param reqQnaListDTO
     * @return
     */
    @Override
    public ResQnaListDTO getQnaManageList(ReqQnaListDTO reqQnaListDTO) {
        BizSrchQnaDTO bizSrchQnaDTO = BizSrchQnaDTO.builder()
                .viewYn("Y")
                .srchSttDt(reqQnaListDTO.getSrchSttDt())
                .srchStpDt(reqQnaListDTO.getSrchStpDt())
                .title(reqQnaListDTO.getSrchTitle())
                .crtrNm(reqQnaListDTO.getSrchCrtrNm())
                .offset(reqQnaListDTO.getOffset())
                .limit(reqQnaListDTO.getLimit())
                .build();

        List<QnaDTO> qnaDTOs = bizQna.findList(bizSrchQnaDTO).stream()
                .map(bizQnaDTO -> QnaDTO.builder()
                        .qnaUuid(bizQnaDTO.getQnaUuid())
                        .title(bizQnaDTO.getTitle())
                        .crtrNm(bizQnaDTO.getCrtrNm())
                        .crtnDt(bizQnaDTO.getCrtnDt())
                        .answerYn(isNotNull(bizQnaDTO.getAnswer()) ? "Y" : "N")
                        .build())
                .toList();

        Integer totalCount = bizQna.count(bizSrchQnaDTO);

        return ResQnaListDTO.builder()
                .totalCount(totalCount)
                .qnaList(qnaDTOs)
                .build();
    }

    /**
     * 게시판관리 > QNA > 상세 조회
     * QNA 상세 조회
     *
     * @param reqQnaDetailDTO
     * @return
     */
    @Override
    public ResQnaDetailDTO getQnaDetail(ReqQnaDetailDTO reqQnaDetailDTO) {
        BizQnaDTO bizQnaDTO = Optional.ofNullable(bizQna.findOne(reqQnaDetailDTO.getSrchQnaUuid()))
                .orElseThrow(() -> new BadRequestException("[ERROR] 존재하지 않는 QNA입니다. qnaUuid=" + reqQnaDetailDTO.getSrchQnaUuid()));

        QnaDetailDTO qnaDetailDTO = QnaDetailDTO.builder()
                .qnaUuid(bizQnaDTO.getQnaUuid())
                .title(bizQnaDTO.getTitle())
                .question(bizQnaDTO.getQuestion())
                .answer(bizQnaDTO.getAnswer())
                .build();

        return ResQnaDetailDTO.builder()
                .qnaDetail(qnaDetailDTO)
                .build();
    }

    /**
     * 게시판관리 > QNA > 질문 등록/수정
     * QNA 질문 등록/수정 처리
     *
     * @param reqSaveQnaDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResSaveQnaDTO saveQnaMng(ReqSaveQnaDTO reqSaveQnaDTO, String modrUuid) {
        BizQnaDTO bizQnaDTO = BizQnaDTO.builder()
                .qnaUuid(reqSaveQnaDTO.getQnaUuid())
                .viewYn("Y")
                .title(reqSaveQnaDTO.getTitle())
                .question(reqSaveQnaDTO.getQuestion())
                .questionCrtrUuid(modrUuid)
                .crtrUuid(modrUuid)
                .modrUuid(modrUuid)
                .build();

        String qnaUuid = bizQna.executeSave(bizQnaDTO);

        return ResSaveQnaDTO.builder()
                .qnaUuid(qnaUuid)
                .build();
    }

    /**
     * 게시판관리 > QNA > 답변 등록/수정
     * QNA 답변 등록/수정 처리
     *
     * @param reqSaveQnaAnswerDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResSaveQnaAnswerDTO saveQnaAnswerMng(ReqSaveQnaAnswerDTO reqSaveQnaAnswerDTO, String modrUuid) {
        BizQnaDTO bizQnaDTO = BizQnaDTO.builder()
                .qnaUuid(reqSaveQnaAnswerDTO.getQnaUuid())
                .answer(reqSaveQnaAnswerDTO.getAnswer())
                .answerCrtrUuid(modrUuid)
                .modrUuid(modrUuid)
                .build();

        String qnaUuid = bizQna.executeModify(bizQnaDTO);

        return ResSaveQnaAnswerDTO.builder()
                .qnaUuid(qnaUuid)
                .build();
    }

    /**
     * 게시판관리 > QNA > 삭제
     * QNA 삭제 처리
     *
     * @param reqRemoveQnaDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResRemoveQnaDTO removeQna(ReqRemoveQnaDTO reqRemoveQnaDTO, String modrUuid) {
        reqRemoveQnaDTO.getQnaUuidList()
                .forEach(qnaUuid -> bizQna.executeRemove(qnaUuid, modrUuid));

        return ResRemoveQnaDTO.builder()
                .qnaUuidList(reqRemoveQnaDTO.getQnaUuidList())
                .build();
    }
}
