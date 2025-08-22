package com.ssg.pjt.platform.backoffice.api.system.admin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 권한 그룹 상세 목록", example = "관리자 권한 그룹 상세 목록")
public class AdminAuthGrpDtlDTO {

    @Schema(description = "관리자 권한 상세 고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthUuid")
    private String adminAuthUuid;     /* 관리자권한상세고유id */

    @Schema(description = "권한 그룹 관리 고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;     /* 권한그룹관리고유id */

    @Schema(description = "관리자 권한 상세 설명", example = "테스트권한")
    @JsonProperty(value = "adminAuthDesc")
    private String adminAuthDesc;     /* 관리자 권한 설명 */

    @Schema(description = "관리자 권한 상세 명 ", example = "테스트권한")
    @JsonProperty(value = "adminAuthNm")
    private String adminAuthNm;     /* 관리자 권한 명 */

    @Schema(description = "삭제여부", example = "N")
    @JsonProperty(value = "delYn")
    private String delYn;     /* 삭제여부 */

    @Schema(description = "인원수", example = "1")
    @JsonProperty(value = "authUserCnt")
    private int authUserCnt;

}
