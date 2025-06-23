package com.ssg.pjt.biz.dto;

import lombok.*;

/**
 * 메뉴 조회 조건 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SrchMenuDTO {

    private String menuNm; // 검색어로 사용할 메뉴명

}
