package com.daon.pjt.biz.common.admin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.daon.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizAdminAuthGrpDtlDTO extends CommonDTO implements Serializable {
    private String adminAuthUuid;     /* 관리자권한상세고유id */
    private String adminAuthGrpUuid;     /* 권한그룹관리고유id */
    private String adminAuthDesc;     /* 관리자권한설명 */
    private String adminAuthNm;     /* 관리자권한명 */
    private String delYn;     /* 삭제여부 */
    private int adminAuthUseCnt; /* 관리자권한적용건수 */

}
