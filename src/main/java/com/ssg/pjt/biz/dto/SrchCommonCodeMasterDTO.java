package com.ssg.pjt.biz.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SrchCommonCodeMasterDTO {

    private String commCdGrpId;     // 공통코드그룹ID
    private String commCdGrpNm;     // 공통코드그룹명
}
