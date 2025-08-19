package com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "메뉴 정보 DTO")
public class ReqRemoveMenuDTO extends CommonDTO implements Serializable {
    @JsonProperty(value = "menuUuid")
    @Schema(description = "메뉴고유ID", example = "e7e5906a-39cb-4231-8217-73d61a476adc")
    private String menuUuid;
}
