package com.ssg.pjt.platform.backoffice.api.common.login.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
/**
 * ResLoginDTO.java
 * 로그인 요청 응답 관련 DTO
 *
 *
 * @author 김윤섭
 * @since 2025-07-29
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-29	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResLoginDTO {

    @JsonProperty(value = "accessToken")
    @Schema(description = "Access Token", example = "eyJ0eXAiOiJKV1QiLC...")
    private String accessToken; /* accessToken */

    @JsonProperty(value = "adminUuid")
    @Schema(description = "관리자 UUID", example = "4522a6f1-88fa-432a-959f-63d54950b099")
    private String adminUuid;               /* 관리자 UUID */

    @JsonProperty(value = "adminLoginId")
    @Schema(description = "관리자 로그인 ID", example = "admin")
    private String adminLoginId;            /* 관리자 로그인 ID */

    @JsonProperty(value = "adminNm")
    @Schema(description = "관리자 이름", example = "홍길동")
    private String adminNm;                 /* 관리자 이름 */


}
