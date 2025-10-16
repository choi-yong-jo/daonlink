package com.daon.pjt.biz.common.menu.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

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

    @Schema(description = "노출여부", example = "")
    private String viewYn;             /* 노출여부 */

    @Schema(description = "조회가능여부", example = "")
    private String srchYn;             /* 조회가능여부 */

    @Schema(description = "저장가능여부", example = "")
    private String saveYn;             /* 저장가능여부 */

    @Schema(description = "요청가능여부", example = "")
    private String reqYn;              /* 요청가능여부 */

    @Schema(description = "결재가능여부(승인/반려)", example = "")
    private String apprYn;             /* 결재가능여부(승인/반려) */

    @Schema(description = "출력가능여부", example = "")
    private String printYn;                /* 출력가능여부 */

    @Schema(description = "서브메뉴목록", example = "")
    private List<BizMenuDTO> subMenuList;    /*서브메뉴목록*/

    @Schema(description = "메뉴 순번", example = "")
    private int sortSeq;    /* 메뉴 순번 */
}
