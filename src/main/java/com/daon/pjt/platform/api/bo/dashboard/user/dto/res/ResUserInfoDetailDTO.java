package com.daon.pjt.platform.api.bo.dashboard.user.dto.res;

import com.daon.pjt.platform.api.bo.dashboard.user.dto.UserInfoDetailDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResUserInfoDetailDTO {

    @Schema(description = "사용자 상세 정보", example = "")
    private UserInfoDetailDTO userInfoDetail;

}
