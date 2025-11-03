package com.daon.pjt.platform.api.bo.common.file.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * ReqFileDeleteDTO.java
 * 첨부파일 삭제 요청 DTO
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
public class ReqFileUploadDTO {

    @Schema(description = "첨부파일연결고유ID", example = "")
    private String atchmflCnncUuid;

    @Schema(description = "파일 목록", example = "")
    private List<MultipartFile> files;

}
