package com.ssg.pjt.platform.backoffice.api.common.menu.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import lombok.*;

import java.util.List;

/**
 * ResMenuDTO.java
 * LNB Menu DTO
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResAuthMenuDTO {

    List<BizMenuDTO> menuList;  /* 메뉴 목록 */

}
