package com.ssg.pjt.platform.backoffice.api.system.admin.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
@Schema(description = "관리자 정보", example = "관리자 정보")
public class ReqSaveAdminDTO implements Serializable {

    @JsonProperty(value = "adminUuid")
    @Schema(description = "관리자 고유ID", example = "admin-uuid-123")
    private String adminUuid;

    @JsonProperty(value = "adminLoginId")
    @Schema(description = "관리자 로그인 ID", example = "admin123")
    private String adminLoginId;

    @JsonProperty(value = "adminNm")
    @Schema(description = "관리자 이름", example = "홍길동")
    private String adminNm;

    @JsonProperty(value = "adminPw")
    @Schema(description = "관리자 비밀번호", example = "Test123$")
    private String adminPw;

    @JsonProperty(value = "mobileNo")
    @Schema(description = "휴대전화 번호", example = "01012345678")
    private String mobileNo;

    @JsonProperty(value = "emailRegTypeCd")
    @Schema(description = "이메일 등록 유형 코드(직접입력, 코드선택)", example = "직접입력")
    private String emailRegTypeCd;

    @JsonProperty(value = "emailRegTypeCdNm")
    @Schema(description = "이메일 등록 유형 코드명", example = "직접입력")
    private String emailRegTypeCdNm;

    @JsonProperty(value = "emailId")
    @Schema(description = "이메일 아이디", example = "admin")
    private String emailId;

    @JsonProperty(value = "emailAddrCd")
    @Schema(description = "이메일 주소 코드", example = "gmail.com")
    private String emailAddrCd;

    @JsonProperty(value = "emailAddrCdNm")
    @Schema(description = "이메일 주소 코드명", example = "Gmail")
    private String emailAddrCdNm;

    @JsonProperty(value = "fullEmailAddr")
    @Schema(description = "전체 이메일 주소", example = "admin@gmail.com")
    private String fullEmailAddr;

    @JsonProperty(value = "faAuthYn")
    @Schema(description = "2단계인증여부", example = "Y")
    private String faAuthYn;

    @JsonProperty(value = "adminStatCd")
    @Schema(description = "관리자 상태 코드", example = "01")
    private String adminStatCd;

    @JsonProperty(value = "adminStatCdNm")
    @Schema(description = "관리자 상태 코드명", example = "활성")
    private String adminStatCdNm;

    @JsonProperty(value = "adminAuthGrpId")
    @Schema(description = "관리자 권한 그룹 UUID", example = "auth-grp-uuid-123")
    private String adminAuthGrpUuid;

    @JsonProperty(value = "adminAuthGrpNm")
    @Schema(description = "관리자 권한 그룹명", example = "시스템 관리자")
    private String adminAuthGrpNm;

    @JsonProperty(value = "adminAuthId")
    @Schema(description = "관리자 권한 UUID", example = "admin-auth-uuid-123")
    private String adminAuthUuid;

    @JsonProperty(value = "adminAuthNm")
    @Schema(description = "관리자 권한명", example = "시스템 관리")
    private String adminAuthNm;

    
    @JsonProperty(value = "delYn")
    @Schema(description = "삭제 여부", example = "N")
    private String delYn;

}
