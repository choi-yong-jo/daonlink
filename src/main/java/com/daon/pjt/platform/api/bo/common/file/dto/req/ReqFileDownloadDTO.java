package com.daon.pjt.platform.api.bo.common.file.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ReqFileDownloadDTO.java
 * 첨부파일 다운로드 요청 DTO
 *
 * @author 황인휘
 * @since 2025-10-21
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-21	황인휘				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqFileDownloadDTO {

    @Schema(description = "첨부파일연결고유ID", example = "")
    private String srchAtchmflCnncUuid;

    @Schema(description = "파일 고유ID", example = "file-uuid-001")
    private String srchFileUuid;

}
