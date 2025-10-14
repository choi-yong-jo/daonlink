package com.daon.pjt.biz.common.jwt.dto;

import lombok.*;

/**
 * BizJwtTokenDTO.java
 * 비즈니스 JWT TOKEN DTO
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
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class BizJwtTokenDTO {

    private String tokenId; /* 토큰KEY */
    private String adminUuid; /* 사용자 유일키 */
    private String adminLoginId; /* 사용자 로그인 ID*/
    private String adminNm; /* 사용자명 */
    private String role; /* 권한룰셋 */
    private long exp;
    private String expireDate; /* 토큰만료시간 */
    private long iat;
    private String issuedDate; /* 토큰생성시간 */

}
