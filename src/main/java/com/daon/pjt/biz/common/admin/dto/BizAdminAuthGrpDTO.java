package com.daon.pjt.biz.common.admin.dto;


import com.daon.pjt.core.extend.dto.CommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizAdminAuthGrpDTO extends CommonDTO implements Serializable {

    private String adminAuthGrpUuid;     /* 권한그룹관리고유id */
    private String adminAuthGrpNm;     /* 관리자권한그룹명 */
    private String adminAuthGrpDesc;     /* 관리자권한그룹설명 */
    private String delYn;     /* 삭제여부 */
    private int adminAuthUseCnt;         /* 관리자권한적용건수 */

    private String modrUuid;
    private String modrNm;
    private LocalDateTime modiDttm;


}
