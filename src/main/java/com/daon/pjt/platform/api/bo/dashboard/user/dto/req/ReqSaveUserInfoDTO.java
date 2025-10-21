package com.daon.pjt.platform.api.bo.dashboard.user.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveUserInfoDTO implements Serializable {

    @Schema(description = "관리자 로그인 아이디", example = "admin01")
    private String adminLoginId;

    @NotBlank(message = "E9100,현재 관리자비밀번호")
    @Schema(description = "관리자 이름", example = "홍길동")
    private String adminNm;

    @NotBlank(message = "E9100,현재 관리자비밀번호")
    @Schema(description = "휴대폰번호", example = "01012345678")
    private String mobileNum;

    @NotBlank(message = "E9100,이메일 등록 구분 코드")
    @Schema(description = "이메일 등록 구분 코드", example = "010")
    private String emailRegTypCd;

    @NotBlank(message = "E9100,이메일 아이디")
    @Schema(description = "이메일 아이디", example = "user.email")
    private String emailId;

    @NotBlank(message = "E9100,이메일 도메인 코드")
    @Schema(description = "이메일 도메인 코드", example = "gmail.com")
    private String emailAddrCd;

    @NotBlank(message = "E9100,전체 이메일 주소")
    @Schema(description = "전체 이메일 주소", example = "user.email@gmail.com")
    private String fullEmailAddr;

}
