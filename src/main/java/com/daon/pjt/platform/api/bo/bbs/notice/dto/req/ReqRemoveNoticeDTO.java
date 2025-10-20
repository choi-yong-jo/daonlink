package com.daon.pjt.platform.api.bo.bbs.notice.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * ReqRemoveNoticeDTO.java
 * 공지사항 삭제 요청 DTO
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성
 * </pre>
 * @since 2025-10-16
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqRemoveNoticeDTO implements Serializable {

    @NotEmpty(message = "E9100,삭제할 공지사항 게시글고유ID")
    @Schema(description = "공지사항 게시글고유ID 목록")
    @JsonProperty(value = "boardUuidList")
    private List<String> boardUuidList;

}
