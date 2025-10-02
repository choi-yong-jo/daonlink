package com.daon.pjt.biz.common.login.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;

/**
 * 로그인이력관리DTO
 * @date 2025-07-31
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class BizLoginLogDTO extends CommonDTO implements Serializable {
    private String loginLogUuid;    /* 로그인이력고유id */
    private String adminLoginId;  /* 관리자로그인id */
    private String clientIp;         /* client ip 주소  */
    private String userAgent;      /* user_agent  */
    private String rsltCd;         /* 결과코드 */
    private String rsltMsg;        /* 결과메시지*/
    private String crtrUuid;       /* 생성자고유id */
    private String crtnDttm;       /* 생성일시 */
    private String modrUuid;       /* 변경자고유id */
    private String modiDttm;       /* 변경일시 */
}
