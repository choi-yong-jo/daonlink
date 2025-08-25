package com.ssg.pjt.platform.backoffice.api.common.login.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

/**
 * ResLoginDTO.java
 * 로그인 요청 응답 관련 DTO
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
public class ReqLoginDTO extends CommonDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotBlank(message = "E9100,로그인ID")
    @JsonProperty(value = "loginId")
    @Schema(description = "로그인 ID", example = "admintest")
    private String loginId;

    @NotBlank(message = "E9100,로그인 비밀번호")
    @JsonProperty(value = "loginPw")
    @Schema(description = "로그인 비밀번호", example = "Test@1234")
    private String loginPw;

    private String clientIp;
    private String userAgent;
}
