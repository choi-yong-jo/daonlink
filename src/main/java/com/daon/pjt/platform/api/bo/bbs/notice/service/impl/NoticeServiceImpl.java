package com.daon.pjt.platform.api.bo.bbs.notice.service.impl;

import com.daon.pjt.biz.common.bbs.board.BizBoard;
import com.daon.pjt.biz.common.bbs.board.dto.BizBoardDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import com.daon.pjt.core.config.exception.BadRequestException;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.NoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.NoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.req.ReqSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResNoticeListDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResRemoveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.res.ResSaveNoticeDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.service.NoticeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Optional.ofNullable;

/**
 * 게시판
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
@Slf4j
@Service(value = "BackofficeNoticeServiceImpl")
@RequiredArgsConstructor
public class NoticeServiceImpl implements NoticeService {

    private final BizBoard bizBoard;

    /**
     * 게시판관리 > 공지사항 > 조회
     * 공지사항 목록 조회
     *
     * @param reqNoticeListDTO
     * @return
     */
    @Override
    public ResNoticeListDTO getNoticeManageList(ReqNoticeListDTO reqNoticeListDTO) {
        BizSrchBoardDTO bizSrchBoardDTO = BizSrchBoardDTO.builder()
                .title(reqNoticeListDTO.getSrchTitle())
                .boardStatTypCd(reqNoticeListDTO.getSrchBoardStatTypCd())
                .boardCtgryCd(reqNoticeListDTO.getSrchCtgryCd())
                .srchSttDt(reqNoticeListDTO.getSrchSttDt())
                .srchStpDt(reqNoticeListDTO.getSrchStpDt())
                .crtrNm(reqNoticeListDTO.getSrchCrtrNm())
                .offset(reqNoticeListDTO.getOffset())
                .limit(reqNoticeListDTO.getLimit())
                .build();

        List<NoticeDTO> noticeDTOs = bizBoard.findList(bizSrchBoardDTO).stream()
                .map(bizBoardDTO -> NoticeDTO.builder()
                        .boardUuid(bizBoardDTO.getBoardUuid())
                        .boardStatTypCd(bizBoardDTO.getBoardStatTypCd())
                        .viewSttDt(bizBoardDTO.getViewSttDt())
                        .viewStpDt(bizBoardDTO.getViewStpDt())
                        .title(bizBoardDTO.getTitle())
                        .crtrNm(bizBoardDTO.getCrtrNm())
                        .crtnDt(bizBoardDTO.getCrtnDt())
                        .build())
                .toList();

        Integer totalCount = bizBoard.count(bizSrchBoardDTO);

        return ResNoticeListDTO.builder()
                .totalCount(totalCount)
                .noticeList(noticeDTOs)
                .build();
    }

    /**
     * 게시판관리 > 공지사항 > 상세 조회
     * 공지사항 상세 조회
     *
     * @param reqNoticeDetailDTO
     * @return
     */
    @Override
    public ResNoticeDetailDTO getNoticeDetail(ReqNoticeDetailDTO reqNoticeDetailDTO) {
        BizBoardDTO bizBoardDTO = ofNullable(bizBoard.findOne(reqNoticeDetailDTO.getSrchBoardUuid()))
                .orElseThrow(() -> new BadRequestException("[ERROR] 존재하지 않는 공지사항입니다. boardUuid=" + reqNoticeDetailDTO.getSrchBoardUuid()));

        NoticeDetailDTO noticeDetailDTO = NoticeDetailDTO.builder()
                .boardUuid(bizBoardDTO.getBoardUuid())
                .title(bizBoardDTO.getTitle())
                .boardStatTypCd(bizBoardDTO.getBoardStatTypCd())
                .boardCtgryCd(bizBoardDTO.getBoardCtgryCd())
                .viewYn(bizBoardDTO.getViewYn())
                .viewSttDt(bizBoardDTO.getViewSttDt())
                .viewStpDt(bizBoardDTO.getViewStpDt())
                .cntnt(bizBoardDTO.getCntnt())
                .atchmflCnncUuid(bizBoardDTO.getAtchmflCnncUuid()) //TODO 첨부파일 컴포넌트 개발 완료 후 필요 파라미터 세팅 수정
                .combineUuid(null) //TODO 첨부파일 컴포넌트 개발 완료 후 필요 파라미터 세팅 수정
                .build();

        return ResNoticeDetailDTO.builder()
                .noticeDetail(noticeDetailDTO)
                .build();
    }

    /**
     * 게시판관리 > 공지사항 > 등록/수정
     * 공지사항 등록/수정 처리
     *
     * @param reqSaveNoticeDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResSaveNoticeDTO saveNoticeMng(ReqSaveNoticeDTO reqSaveNoticeDTO, String modrUuid) {
        BizBoardDTO bizBoardDTO = BizBoardDTO.builder()
                .boardUuid(reqSaveNoticeDTO.getBoardUuid())
                .boardStatTypCd(reqSaveNoticeDTO.getBoardStatTypCd())
                .boardCtgryCd(reqSaveNoticeDTO.getBoardCtgryCd())
                .viewYn(reqSaveNoticeDTO.getViewYn())
                .viewSttDt(reqSaveNoticeDTO.getViewSttDt().replaceAll("-", ""))
                .viewStpDt(reqSaveNoticeDTO.getViewStpDt().replaceAll("-", ""))
                .title(reqSaveNoticeDTO.getTitle())
                .cntnt(reqSaveNoticeDTO.getCntnt())
                .atchmflCnncUuid(reqSaveNoticeDTO.getAtchmflCnncUuid())
                .combineUuid(reqSaveNoticeDTO.getCombineUuid())
                .modrUuid(modrUuid)
                .crtrUuid(modrUuid)
                .build();

        String boardUuid = bizBoard.executeSave(bizBoardDTO);

        return ResSaveNoticeDTO.builder()
                .boardUuid(boardUuid)
                .build();
    }

    /**
     * 게시판관리 > 공지사항 > 삭제
     * 공지사항 삭제 처리
     *
     * @param reqRemoveNoticeDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResRemoveNoticeDTO removeNotice(ReqRemoveNoticeDTO reqRemoveNoticeDTO, String modrUuid) {
        reqRemoveNoticeDTO.getBoardUuidList()
                .forEach(boardUuid -> bizBoard.executeRemove(boardUuid, modrUuid));

        return ResRemoveNoticeDTO.builder()
                .boardUuidList(reqRemoveNoticeDTO.getBoardUuidList())
                .build();
    }
}
