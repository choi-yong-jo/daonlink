package com.ssg.pjt.biz.common.admin.dto;

import com.ssg.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;


@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class SrchAdminDTO extends CommonDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String srchAdminUuid;       /* 관리자고유id */
    private String srchAdminLoginId;    /* 관리자고유id */
    private String srchAdminPw;         /* 관리자비밀번호 */
}
