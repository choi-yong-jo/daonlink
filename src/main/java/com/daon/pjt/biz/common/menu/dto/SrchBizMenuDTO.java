package com.daon.pjt.biz.common.menu.dto;

import lombok.*;

import java.io.Serializable;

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
public class SrchBizMenuDTO implements Serializable {

    private String srchAdminAuthGrpUuid;    /* 권한그룹관리고유id */
    private String srchAdminAuthUuid;       /* 관리자권한고유id */

    private String srchMenuUuid;        /* 메뉴고유id */
    private String srchUpperMenuUuid;    /* 상위메뉴고유id */
    private int srchMenuDept;            /* 메뉴깊이 */
    private String srchMenuNm;    /* 검색용 메뉴명 */
}
