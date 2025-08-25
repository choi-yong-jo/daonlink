package com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "메뉴 정보 DTO")
public class ReqSaveMenuDTO {
    @Schema(description = "메뉴고유ID", example = "menu-uuid-123")
    private String menuUuid;
    @Schema(description = "메뉴코드", example = "MENU001")
    private String menuCode;

    @NotBlank(message = "E9101,메뉴명")
    @Size(max = 50, message = "E9103, 메뉴명, 50")
    @Schema(description = "메뉴명", example = "대시보드", required = true)
    private String menuNm;

    @Schema(description = "메뉴설명", example = "시스템 대시보드 메뉴")
    private String menuDesc;
    @Schema(description = "메뉴아이콘이미지경로", example = "/images/icons/dashboard.png")
    private String menuIconImgPath;
    @Schema(description = "메뉴URL", example = "/dashboard")
    private String menuUrl;
    @Schema(description = "메뉴깊이", example = "1")
    private int menuDept;
    @Schema(description = "상위메뉴고유ID", example = "parent-menu-uuid")
    private String upperMenuUuid;
    @Schema(description = "상위메뉴코드", example = "PARENT001")
    private String upperMenuCd;
    @Schema(description = "정렬순서", example = "1")
    private Integer sortSeq;
    @Schema(description = "삭제여부 (Y/N)", example = "N")
    private String delYn;
    @Schema(description = "노출여부 (Y/N)", example = "Y")
    private String viewYn;
    @Schema(description = "생성자 고유ID", example = "user-uuid-123")
    private String crtrUuid;
    @Schema(description = "생성일시")
    private LocalDateTime crtnDttm;
    @Schema(description = "수정자 고유ID", example = "user-uuid-456")
    private String modrUuid;
    @Schema(description = "수정일시")
    private LocalDateTime modiDttm;
}
