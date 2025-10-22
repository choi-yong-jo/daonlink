package com.daon.pjt.platform.api.bo.system.admin.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ReqAdminListDTO.java
 * 관리자 조회 요청 DTO
 *
 * @author 김윤섭
 * @since 2025-08-13
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-13	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqAdminListDTO {

    @Schema(description = "관리자명", example = "")
    @JsonProperty( value = "srchAdminNm")
    private String srchAdminNm;     /* 관리자명 */

    @Schema(description = "권한별", example = "")
    @JsonProperty( value = "srchAdminAuthGrpUuid")
    private String srchAdminAuthGrpUuid;    /* 권한별 */

    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @Schema(description = "출력행수", example = "")
    private Integer limit;
}
