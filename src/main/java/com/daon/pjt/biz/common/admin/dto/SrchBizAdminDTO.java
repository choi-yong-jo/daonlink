package com.daon.pjt.biz.common.admin.dto;

import com.daon.pjt.core.extend.dto.SrchCommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;


@Setter
@Getter
@SuperBuilder
@AllArgsConstructor
/*@RequiredArgsConstructor*/
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrchBizAdminDTO extends SrchCommonDTO {
    private String srchAdminNm;         /* 관리자명 */
    private String srchAdminUuid;       /* 관리자고유id */
    private String srchAdminLoginId;    /* 관리자고유id */
    private String srchAdminPw;         /* 관리자비밀번호 */
    private String srchAdminAuthGrpUuid; /* 관리자권한그룹고유ID */
    private String srchAdminAuthGrpNm;  /* 관리자권한그룹명 */
    private String srchAdminAuthUuid; /* 관리자권한상세고유ID */
    private int srchMenuDept; /*메뉴Dept*/
    private String srchUpperMenuUuid; /*상위메뉴고유ID*/

}
