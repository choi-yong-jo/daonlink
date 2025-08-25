package com.ssg.pjt.platform.backoffice.api.system.admin.dto.req;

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
@Schema(description = "관리자 삭제", example = "관리자 삭제")
public class ReqRemoveAdminDTO implements Serializable {

    @JsonProperty(value = "removeAdminUuidList")
    @Schema(description = "관리자 고유ID", example = "admin-uuid-123")
    private List<String> adminUuidList;
}
