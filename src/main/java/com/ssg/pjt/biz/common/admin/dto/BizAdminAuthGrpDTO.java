package com.ssg.pjt.biz.common.admin.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizAdminAuthGrpDTO  implements Serializable {

    private String adminAuthGrpUuid;     /* 권한그룹관리고유id */
    private String adminAuthGrpNm;     /* 관리자권한그룹명 */
    private String adminAuthGrpDesc;     /* 관리자권한그룹설명 */
    private String delYn;     /* 삭제여부 */

}
