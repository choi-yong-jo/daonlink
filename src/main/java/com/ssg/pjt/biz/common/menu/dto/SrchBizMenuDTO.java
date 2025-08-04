package com.ssg.pjt.biz.common.menu.dto;

import lombok.*;

/**
 * SrchBizMenuDTO.java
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
public class SrchBizMenuDTO {

    private String adminAuthGrpUuid;    /* 권한그룹관리고유id */
    private String adminAuthUuid;       /* 관리자권한고유id */
    private String menuUuid;        /* 메뉴고유id */
    private int menuDept;            /* 메뉴깊이 */
}
