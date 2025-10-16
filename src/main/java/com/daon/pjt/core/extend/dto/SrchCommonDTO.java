package com.daon.pjt.core.extend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * [공통] DTO
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class SrchCommonDTO extends CommonDTO {
    private Integer offset; /* page */
    private Integer limit;  /* page */
}
