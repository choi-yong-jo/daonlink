package com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/**
 * ResMenuDTO.java
 * 공통코드 조회요청 응답 DTO
 *
 * @author 김윤섭
 * @since 2025-08-01
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-01	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResMenuManagementDTO {
    private String test;
}
