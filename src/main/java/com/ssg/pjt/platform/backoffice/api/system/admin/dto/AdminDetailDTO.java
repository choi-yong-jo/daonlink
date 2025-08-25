package com.ssg.pjt.platform.backoffice.api.system.admin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 상세 정보", example = "관리자 상세 정보")
public class AdminDetailDTO {


    @Schema(description = "관리자 고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "adminUuid")
    private String adminUuid;


    @Schema(description = "관리자 로그인 ID", example = "admin123")
    @JsonProperty(value = "adminLoginId")
    private String adminLoginId;


    @Schema(description = "관리자 이름", example = "홍길동")
    @JsonProperty(value = "adminNm")
    private String adminNm;


    @Schema(description = "휴대전화 번호", example = "01012345678")
    @JsonProperty(value = "mobileNo")
    private String mobileNo;


    @Schema(description = "2단계인증여부", example = "Y")
    @JsonProperty(value = "faAuthYn")
    private String faAuthYn;


    @Schema(description = "이메일 등록 유형 코드(직접입력, 코드선택)", example = "직접입력")
    @JsonProperty(value = "emailRegTypeCd")
    private String emailRegTypeCd;


    @Schema(description = "이메일 등록 유형 코드명", example = "직접입력")
    @JsonProperty(value = "emailRegTypeCdNm")
    private String emailRegTypeCdNm;


    @Schema(description = "이메일 아이디", example = "admin")
    @JsonProperty(value = "emailId")
    private String emailId;


    @Schema(description = "이메일 주소 코드", example = "gmail.com")
    @JsonProperty(value = "emailAddrCd")
    private String emailAddrCd;


    @Schema(description = "이메일 주소 코드명", example = "Gmail")
    @JsonProperty(value = "emailAddrCdNm")
    private String emailAddrCdNm;


    @Schema(description = "전체 이메일 주소", example = "admin@gmail.com")
    @JsonProperty(value = "fullEmailAddr")
    private String fullEmailAddr;


    @Schema(description = "관리자 상태 코드", example = "01")
    @JsonProperty(value = "adminStatCd")
    private String adminStatCd;


    @Schema(description = "관리자 상태 코드명", example = "활성")
    @JsonProperty(value = "adminStatCdNm")
    private String adminStatCdNm;


    @Schema(description = "관리자 권한 그룹 UUID", example = "auth-grp-uuid-123")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;


    @Schema(description = "관리자 권한 그룹명", example = "시스템 관리자")
    @JsonProperty(value = "adminAuthGrpNm")
    private String adminAuthGrpNm;


    @Schema(description = "관리자 권한 UUID", example = "admin-auth-uuid-123")
    @JsonProperty(value = "adminAuthUuid")
    private String adminAuthUuid;


    @Schema(description = "관리자 권한명", example = "시스템 관리")
    @JsonProperty(value = "adminAuthNm")
    private String adminAuthNm;


    @Schema(description = "삭제 여부", example = "N")
    @JsonProperty(value = "delYn")
    private String delYn;


    @Schema(description = "생성자 고유ID", example = "user-uuid-123")
    @JsonProperty(value = "crtrUuid")
    private String crtrUuid;


    @Schema(description = "생성 일시")
    @JsonProperty(value = "crtnDttm")
    private String crtnDttm;


    @Schema(description = "변경자 고유ID", example = "user-uuid-456")
    @JsonProperty(value = "modrUuid")
    private String modrUuid;


    @Schema(description = "변경 일시")
    @JsonProperty(value = "modiDttm")
    private String modiDttm;

}
