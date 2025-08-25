package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto;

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
@Schema(description = "관리자 권한 메뉴 매핑 목록", example = "관리자 권한 메뉴 매핑 목록")
public class AdminAuthMenuMappingListDTO {

    @Schema(description = "관리자권한메뉴매핑고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "adminAuthMenuMppUuid")
    private String adminAuthMenuMppUuid;

    @Schema(description = "관리자권한상세고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "adminAuthUuid")
    private String adminAuthUuid;

    @Schema(description = "메뉴고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "menuUuid")
    private String menuUuid;

    @Schema(description = "메뉴명", example = "테스트")
    @JsonProperty(value = "menuNm")
    private String menuNm;

    @Schema(description = "상위메뉴고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "upperMenuUuid")
    private String upperMenuUuid;


    @Schema(description = "메뉴단계", example = "1")
    @JsonProperty(value = "menuDept")
    private int menuDept;


    @Schema(description = "노출여부", example = "N")
    @JsonProperty(value = "viewYn")
    private String viewYn;

    @Schema(description = "조회가능여부", example = "N")
    @JsonProperty(value = "srchYn")
    private String srchYn;

    @Schema(description = "저장가능여부", example = "N")
    @JsonProperty(value = "saveYn")
    private String saveYn;

    @Schema(description = "결재요청가능여부", example = "N")
    @JsonProperty(value = "reqYn")
    private String reqYn;

    @Schema(description = "결재가능여부", example = "N")
    @JsonProperty(value = "apprYn")
    private String apprYn;

    @Schema(description = "출력가능여부", example = "N")
    @JsonProperty(value = "printYn")
    private String printYn;


    @Schema(description = "출력가능여부", example = "N")
    @JsonProperty(value = "isLeaf")
    private boolean isLeaf;

    @Schema(description = "출력가능여부", example = "N")
    @JsonProperty(value = "expanded")
    private boolean expanded;

    @Schema(description = "출력가능여부", example = "N")
    @JsonProperty(value = "loaded")
    private boolean loaded;

}
