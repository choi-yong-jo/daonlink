package com.exam.pjt.platform.toyota.dto.login;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 로그인 응답 Parameter DTO
 *
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResLoginDTO {

    /**
    * 고유한 내부 사용자 ID
    */
    @JsonProperty(value = "UserId")
    private int userId;
    /**
     * 인증 토큰
     */
    @JsonProperty(value = "Token")
    private String token;
    /**
     * 인증 토큰 만료일 시간
     */
    @JsonProperty(value = "ExpireAt")
    private String expireAt;
    /**
     * 임시 비밀번호가 재설정되면 true로 전송되는 플래그입니다.
     * 이 플래그에 따라 비밀번호 변경이 시행됩니다.
     */
    @JsonProperty(value = "PwdChangeRequired")
    private boolean pwdChangeRequired;
    /**
     * 사용자의 전체 이름(UI 라벨: 사용자 이름)
     */
    @JsonProperty(value = "FullName")
    private String fullName;
    /**
     * 강제 비밀번호 변경 이유 코드. "PwdChangeRequired"가 true인 경우 이유 코드는 다음과 같습니다.
     * 1 = 임시 비밀번호
     * 2 = 오래된 비밀번호
     */
    @JsonProperty(value = "ReasonCode")
    private short reasonCode;
    /**
     * 콜센터 상담원의 CTI ID
     */
    @JsonProperty(value = "CtiId")
    private int ctiId;
    /**
     * 1=AdminRole
     * 2=UserRole
     */
    @JsonProperty(value = "RoleTypeId")
    private short roleTypeId;
    /**
     * 역할 유형 이름
     */
    @JsonProperty(value = "RoleType")
    private String roleType;
    /**
     * CallCenter 상담원의 전화 내선 번호
     */
    @JsonProperty(value = "CtiDeviceNo")
    private String ctiDeviceNo;
    /**
     * 기능에 대한 허가
     */
    @JsonProperty(value = "FeatureCode")
    private String featureCode;

}
