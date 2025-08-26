package com.ssg.pjt.platform.backoffice.api.system.admin.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResAdminCheckDTO {

    @Schema(description = "관리자중복여부", example = "N")
    @JsonProperty(value = "adminDuplicateYn")
    private boolean adminDuplicateYn;

}
