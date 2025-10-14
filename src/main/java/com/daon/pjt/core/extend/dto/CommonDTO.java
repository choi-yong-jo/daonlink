package com.daon.pjt.core.extend.dto;

import lombok.*;

import java.io.Serializable;

/**
 * [공통] DTO
 */
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class CommonDTO implements Serializable {

    private String registId; /* 생성/변경자 ID */

}
