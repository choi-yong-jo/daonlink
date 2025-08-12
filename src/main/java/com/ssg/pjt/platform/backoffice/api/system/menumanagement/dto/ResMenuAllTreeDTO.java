package com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class ResMenuAllTreeDTO implements Serializable {

    @Schema(description = "메뉴목록", example = "")
    @JsonProperty(value = "menuTreeList")
    private List<BizMenuDTO> menuTreeList;
}
