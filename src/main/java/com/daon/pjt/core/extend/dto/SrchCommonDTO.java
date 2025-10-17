package com.daon.pjt.core.extend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * [검색 공통] DTO
 */
@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class SrchCommonDTO {
    private Integer offset; /* page */
    private Integer limit;  /* page */
}
