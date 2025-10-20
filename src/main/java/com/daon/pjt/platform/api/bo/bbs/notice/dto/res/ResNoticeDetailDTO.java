package com.daon.pjt.platform.api.bo.bbs.notice.dto.res;

import com.daon.pjt.platform.api.bo.bbs.notice.dto.NoticeDetailDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ResNoticeDetailDTO.java
 * 공지사항 상세 요청 응답 DTO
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
 *   2025-10-16	김예림		    최초 작성
 * </pre>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResNoticeDetailDTO {

    @Schema(description = "공지사항 상세 정보", example = "")
    private NoticeDetailDTO noticeDetail;

}
