package com.ssg.pjt.platform.backoffice.api.system.admin.dto.res;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.AdminListDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResAdminListDTO.java
 * 관리자 조회 요청 응답 DTO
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
@Schema(description = "관리자 목록 응답", example = "관리자 목록 응답")
public class ResAdminListDTO {

    @JsonProperty(value = "currentPage")
    private int currentPage;

    @JsonProperty(value = "pageSize")
    private int pageSize;

    @JsonProperty(value = "totalCount")
    private int totalCount;

    @JsonProperty(value = "adminList")
    private List<AdminListDTO> adminList;


}
