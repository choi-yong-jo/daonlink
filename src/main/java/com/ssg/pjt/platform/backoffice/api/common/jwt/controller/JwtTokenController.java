package com.ssg.pjt.platform.backoffice.api.common.jwt.controller;


import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.core.utils.RequestUtils;
import com.ssg.pjt.platform.backoffice.api.common.jwt.service.JwtTokenService;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.ResLoginDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * JwtTokenController.java
 * JWT Token 생성 Controller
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
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiJwtTokenController")
@RequestMapping(value = "/api/jwt")
public class JwtTokenController {

    private final JwtTokenService cJwtTokenService;

    @Operation(summary = "AccessToken", description = "AccessToken 생성")
    @PostMapping("/getAccessToken")
    public ResLoginDTO getAccessToken(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @RequestBody ApiHeaderDTO cApiHeaderDTO) throws Exception {

        log.info("getAccessToken {}", cApiHeaderDTO);

        // 관리자고유ID
        String sAdminUUID = cApiHeaderDTO.getAdminUuid();
        String sAccessToken = cJwtTokenService.createAccessToken( sAdminUUID );

        return ResLoginDTO.builder()
                .accessToken( sAccessToken )
                .build();
    }
}
