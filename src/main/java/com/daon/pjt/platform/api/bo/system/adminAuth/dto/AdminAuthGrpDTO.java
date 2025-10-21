package com.daon.pjt.platform.api.bo.system.adminAuth.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AdminAuthGrpDTO {

    @Schema(description = "권한그룹관리고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;     /* 권한그룹관리고유id */


    @Schema(description = "관리자권한그룹명", example = "테스트용권한그룹")
    @JsonProperty(value = "adminAuthGrpNm")
    private String adminAuthGrpNm;     /* 관리자권한그룹명 */


    @Schema(description = "관리자권한그룹설명", example = "테스트용권한그룹")
    @JsonProperty(value = "adminAuthGrpDesc")
    private String adminAuthGrpDesc;     /* 관리자권한그룹설명 */

    @Schema(description = "관리자권한설정인원수", example = "1")
    @JsonProperty(value = "grpUserCnt")
    private int adminAuthUseCnt;     /* 관리자권한설정인원수 */


    @Schema(description = "삭제여부", example = "N")
    @JsonProperty(value = "delYn")
    private String delYn;     /* 삭제여부 */

    private String modrUuid;
    private String modrNm;
    private LocalDateTime modiDttm;
}
