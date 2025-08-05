package com.ssg.pjt.core.extend.dto;

import com.ssg.pjt.biz.common.admin.mapper.BizAdminMapper;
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
