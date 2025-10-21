package com.daon.pjt.platform.api.bo.dashboard.user.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "업체 목록", example = "업체 목록")
public class UserInfoDetailDTO implements Serializable {

    @Schema(description = "관리자 고유ID", example = "admin-uuid-001")
    private String adminUuid;

    @Schema(description = "관리자 로그인 아이디", example = "admin01")
    private String adminLoginId;

    @Schema(description = "관리자 이름", example = "홍길동")
    private String adminNm;

    @Schema(description = "휴대폰번호", example = "01012345678")
    private String mobileNum;

    @Schema(description = "이메일 등록 구분 코드", example = "010")
    private String emailRegTypCd;

    @Schema(description = "이메일 아이디", example = "user.email")
    private String emailId;

    @Schema(description = "이메일 도메인 코드", example = "gmail.com")
    private String emailAddrCd;

    @Schema(description = "전체 이메일 주소", example = "user.email@gmail.com")
    private String fullEmailAddr;

    @Schema(description = "관리자 권한 그룹 고유ID", example = "auth-group-uuid-001")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자 권한 고유ID", example = "auth-uuid-001")
    private String adminAuthUuid;

}
