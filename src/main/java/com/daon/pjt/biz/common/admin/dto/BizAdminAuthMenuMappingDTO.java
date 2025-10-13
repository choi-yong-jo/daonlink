package com.daon.pjt.biz.common.admin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.daon.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizAdminAuthMenuMappingDTO extends CommonDTO implements Serializable {

    private String adminAuthMenuMppUuid; /* 관리자권한메뉴매핑고유ID */
    private String adminAuthUuid; /* 관리자권한상세고유ID */
    private String menuUuid; /* 메뉴고유ID */
    private String menuNm; /* 메뉴명 */
    private int menuDept; /* 메뉴단계 */
    private String upperMenuUuid; /* 상위메뉴고유ID */
    private String viewYn; /* 노출여부 */
    private String srchYn; /* 조회가능여부 */
    private String saveYn; /* 저장가능여부 */
    private String reqYn; /* 결재요청가능여부 */
    private String apprYn; /* 결재가능여부 */
    private String printYn; /* 출력가능여부 */

}
