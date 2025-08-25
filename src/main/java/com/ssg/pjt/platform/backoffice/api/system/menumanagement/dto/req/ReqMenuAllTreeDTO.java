package com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqMenuAllTreeDTO implements Serializable {
    @Schema(description = "검색어로 사용할 메뉴명", example = "대시보드")
    private String menuNm;
}
