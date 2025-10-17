package com.daon.pjt.platform.api.bo.bbs.notice.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
/**
 * ReqSaveNoticeDTO.java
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
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveNoticeDTO implements Serializable {

    @Schema(description = "게시글고유ID")
    private String boardUuid;

    @NotBlank(message = "E9100,노출구분")
    @Schema(description = "노출구분", example = "00")
    private String boardCtgryCd;

    @NotBlank(message = "E9100,공지구분")
    @Schema(description = "공지구분", example = "0000")
    private String boardStatTypCd;

    @NotBlank(message = "E9100,노출여부")
    @Schema(description = "노출여부", example = "Y")
    private String viewYn;

    @NotBlank(message = "E9100,노출시작일자")
    @Schema(description = "노출시작일자")
    private String viewSttDt;

    @NotBlank(message = "E9100,노출종료일자")
    @Schema(description = "노출종료일자")
    private String viewStpDt;

    @NotBlank(message = "E9100,제목")
    @Size(max = 50)
    @Schema(description = "제목")
    private String title;

    @NotBlank(message = "E9100,내용")
    @Size(max = 4000)
    @Schema(description = "내용")
    private String cntnt;

    @Schema(description = "첨부파일연결고유ID", example = "file-uuid-123")
    private String atchmflCnncUuid;

    @Schema(description = "첨부파일Uuid", example = "combined-file-uuid-123")
    private String combineUuid;
}
