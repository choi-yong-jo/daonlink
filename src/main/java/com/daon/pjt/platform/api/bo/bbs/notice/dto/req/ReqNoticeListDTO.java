package com.daon.pjt.platform.api.bo.bbs.notice.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqNoticeListDTO {

    @Schema(description = "제목", example = "")
    private String srchTitle;

    @NotBlank(message = "E9100,노출구분")
    @Schema(description = "노출구분", example = "00")
    private String srchCtgryCd; // 00:공지사항

    @Schema(description = "공지구분", example = "0000")
    private String srchBoardStatTypCd; // 0000:일반, 9999:긴급

    @Schema(description = "시작일자", example = "")
    private String srchSttDt;

    @Schema(description = "종료일자", example = "")
    private String srchStpDt;

    @Schema(description = "작성자", example = "")
    private String srchCrtrNm;

    @NotBlank(message = "E9100,출력시작행번호")
    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @NotBlank(message = "E9100,출력행수")
    @Schema(description = "출력행수", example = "")
    private Integer limit;
}
