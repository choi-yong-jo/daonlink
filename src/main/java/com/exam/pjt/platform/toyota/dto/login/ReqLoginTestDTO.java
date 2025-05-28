package com.exam.pjt.platform.toyota.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqLoginTestDTO {

    @Schema(description = "사용자 ID", example = "12314", required = true)
    private String sUserId;

    @Schema(description = "사용자 비밀번호", example = "1241241", required = true)
    private String sUserPw;
}
