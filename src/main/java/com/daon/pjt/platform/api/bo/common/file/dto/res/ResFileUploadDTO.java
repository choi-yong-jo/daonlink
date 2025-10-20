package com.daon.pjt.platform.api.bo.common.file.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

/**
 * ResFileUploadDTO.java
 * 첨부파일 업로드 조회요청 응답 DTO
 *
 * @author 김윤섭
 * @since 2025-10-20
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-20	황인휘				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResFileUploadDTO implements Serializable {

    @Schema(description = "첨부파일연결고유ID", example = "")
    String atchmflCnncUuid;

}
