package com.ssg.pjt.bo.menu.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqMenuDTO {

    @Schema(description = "사용자 ID", example = "12314", required = true)
    private String sUserId;

}
