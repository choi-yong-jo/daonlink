package com.daon.pjt.platform.api.bo.bbs.notice.dto.res;


import com.daon.pjt.platform.api.bo.bbs.notice.dto.NoticeListDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResNoticeListDTO.java
 * 공지사항 요청 응답 DTO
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
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResNoticeListDTO {

    @Schema(description = "현재페이지", example = "1")
    private int currentPage;

    @Schema(description = "페이지사이즈", example = "10")
    private int pageSize;

    @Schema(description = "전체건수", example = "144")
    private int totalCount;

    private List<NoticeListDTO> noticeList;

}
