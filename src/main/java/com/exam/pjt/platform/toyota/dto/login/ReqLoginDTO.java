package com.exam.pjt.platform.toyota.dto.login;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 로그인 요청 Parameter DTO
 *
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ReqLoginDTO {

    /**
    * 로그인 사용자 사용자의 이름(UI 라벨: 사용자 ID)
    */
    @JsonProperty(value = "LoginName")
    private String loginName;

    /**
     * Login password of the user
     */
    @JsonProperty(value = "Password")
    private String password;

}
