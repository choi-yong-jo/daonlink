package com.ssg.pjt.platform.api.sample.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

import java.io.Serializable;

/**
 * SrchSampleDTO.java
 * Sample DTO
 *
 *
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SrchSampleDTO implements Serializable {

    @NotBlank(message = "E9100,조회시작일자")
    @Pattern( regexp = "\\d{4}-(0[1-9]|1[012])-(0[1-9]|[12][0-9]|3[01])", message = "E9201")
    @JsonProperty( value = "srchSttDt")
    private String srchSttDt;   /* 조회시작일자 */

    @JsonProperty( value = "srchTitle")
    private String srchTitle;   /* 조회제목 */

}
