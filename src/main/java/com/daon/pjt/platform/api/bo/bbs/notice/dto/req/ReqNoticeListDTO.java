package com.daon.pjt.platform.api.bo.bbs.notice.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ReqNoticeListDTO.java
 * 공지사항 조회 요청 DTO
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
public class ReqNoticeListDTO {

    @Schema(description = "제목", example = "")
    private String srchTitle;

    @Schema(description = "공지구분", example = "")
    private String srchBoardStatTypCd;

    @Schema(description = "노출구분", example = "")
    private String srchCtgryCd;

    @Schema(description = "시작일자", example = "")
    private String srchSttDt;

    @Schema(description = "종료일자", example = "")
    private String srchStpDt;

    @Schema(description = "작성자", example = "")
    private String srchCrtrNm;

    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @Schema(description = "출력행수", example = "")
    private Integer limit;
}
