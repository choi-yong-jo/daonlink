package com.daon.pjt.platform.api.bo.bbs.notice.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
/**
 * ReqNoticeSaveDTO.java
 * 공지사항 등록/수정 요청 DTO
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
 *   2025-10-16	김예림			최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveNoticeDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "공지구분", example = "일반")
    private String boardStatTypCd;

    @Schema(description = "노출구분", example = "공지사항")
    private String boardCtgryCd;

    @Schema(description = "노출여부", example = "")
    private String viewYn;

    @Schema(description = "노출 시작 일자", example = "다온시스템")
    private String viewSttDt;

    @Schema(description = "노출 종료 일자", example = "123-45-67890")
    private String viewStpDt;

    @Schema(description = "내용", example = "")
    private String cntnt;

    @Schema(description = "첨부파일 연결 고유UUID", example = "file-uuid-123")
    private String atchmflCnncUuid;

    @Schema(description = "첨부파일 Uuid", example = "combined-file-uuid-123")
    private String combineUuid;
}
