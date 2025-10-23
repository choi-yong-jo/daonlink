package com.daon.pjt.platform.api.bo.system.adminAuth.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * SrchAdminAuthAdminListDTO.java
 * 관리자 권한 관리 > 관리자 목록 요청 DTO
 *
 * @author 김윤섭
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-20	김윤섭				최초 작성
 * </pre>
 * @since 2025-08-20
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqAdminAuthAdminListDTO {

    @Schema(description = "관리자권한그룹고유ID", example = "")
    @JsonProperty(value = "srchAdminAuthGrpUuid")
    private String srchAdminAuthGrpUuid;    /* 관리자권한그룹고유ID */

    @Schema(description = "관리자권한상세고유ID", example = "")
    @JsonProperty(value = "srchAdminAuthUuid")
    private String srchAdminAuthUuid;    /* 관리자권한상세고유ID */

    @Schema(description = "관리자명", example = "")
    @JsonProperty(value = "srchAdminNm")
    private String srchAdminNm;    /* 관리자명 */
    
    @Schema(description = "관리자ID", example = "")
    @JsonProperty(value = "srchAdminLoginId")
    private String srchAdminLoginId;

    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @Schema(description = "출력행수", example = "")
    private Integer limit;

}
