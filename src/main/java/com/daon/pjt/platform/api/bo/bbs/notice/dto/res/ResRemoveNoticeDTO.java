package com.daon.pjt.platform.api.bo.bbs.notice.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResRemoveNoticeDTO implements Serializable {

    @Schema(description = "공지사항 목록", example = "")
    @JsonProperty(value = "NoticeList")
    private List<String> noticeList;

}
