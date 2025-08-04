package com.ssg.pjt.platform.backoffice.api.common.menu.dto;

import com.ssg.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * BizMenuDTO.java
 * Menu DTO
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class BizMenuDTO extends CommonDTO {

    @Schema(description = "메뉴고유ID", example = "")
    private String menuUuid;               /* 메뉴고유ID */
    @Schema(description = "메뉴코드", example = "")
    private String menuCd;                 /* 메뉴코드 */
    @Schema(description = "메뉴명", example = "")
    private String menuNm;                 /* 메뉴명 */
    @Schema(description = "메뉴설명", example = "")
    private String menuDesc;               /* 메뉴설명 */
    @Schema(description = "메뉴아이콘이미지경로", example = "")
    private String menuIconImgPath;      /* 메뉴아이콘이미지경로 */
    @Schema(description = "메뉴url", example = "")
    private String menuUrl;                /* 메뉴url */
    @Schema(description = "메뉴깊이", example = "")
    private int menuDept;               /* 메뉴깊이 */
    @Schema(description = "상위메뉴고유ID", example = "")
    private String upperMenuUuid;         /* 상위메뉴고유id */
    @Schema(description = "상위메뉴코드", example = "")
    private String upperMenuCd;           /* 상위메뉴코드 */
    @Schema(description = "정렬순서", example = "")
    private int sortSeq;                /* 정렬순서 */
    @Schema(description = "노출여부", example = "")
    private String viewYn;                 /* 노출여부 */
    @Schema(description = "삭제여부", example = "")
    private String delYn;                  /* 삭제여부 */
    @Schema(description = "생성자고유ID", example = "")
    private String crtrUuid;               /* 생성자고유id */
    @Schema(description = "생성일시", example = "")
    private String crtnDttm;               /* 생성일시 */
    @Schema(description = "생성자명", example = "")
    private String crtrNm;               /* 생성자명 */
    @Schema(description = "변경자고유id", example = "")
    private String modrUuid;               /* 변경자고유i0d */
    @Schema(description = "변경일시", example = "")
    private String modiDttm;               /* 변경일시 */
    @Schema(description = "변경자명", example = "")
    private String modiNm;               /* 변경자명 */

}
