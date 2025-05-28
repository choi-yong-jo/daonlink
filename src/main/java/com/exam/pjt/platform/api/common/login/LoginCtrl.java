package com.exam.pjt.platform.api.common.login;

import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.ValidationCheckException;
import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.platform.api.common.login.service.LoginService;
import com.exam.pjt.platform.toyota.dto.login.ResLoginTestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "API_LoginCtrl")
@RequestMapping(value = "/api/1.0.0/login")
public class LoginCtrl {

    private final LoginService cLoginService;

    @Operation(summary = "로그인 테스트", description = "로그인 테스트")
    @PostMapping("/loginProc")
    @ResponseBody
    public ResponseEntity<ResLoginTestDTO> signInProcess(
            // @Parameter(description = "사용자 ID", required = true, example = "12314")
            // @RequestParam String userId,
            // @Parameter(description = "사용자 비밀번호", required = true, example = "1241241")
            // @RequestParam String userPw,
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session) throws Exception {

        String reqBody = ConvertUtils.convertToString(request.getInputStream());
        Map<String, Object> reqMap = ConvertUtils.convertToMap(reqBody);

        // log.info("### reqMap userId: {}", sUserId);
        // log.info("### reqMap userPw: {}", sUserPw);
        log.info("### reqMap: {}", reqMap);
        log.info("### reqMap userId: {}", reqMap.get("userId"));
        log.info("### reqMap userPw: {}", reqMap.get("userPw"));
        // log.info("### reqMap userId: {}", userId);
        // log.info("### reqMap userPw: {}", userPw);

        // if (StringUtils.isNull(sUuserId)) {
        //     throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);
        // }

        // if (StringUtils.isNull(sUserPw)) {
        //     throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);
        // }

        Map<String, Object> pMap = new HashMap<>();
        // pMap.put("loginId", userId);
        // pMap.put("passwd", userPw);
        pMap.put("loginId",reqMap.get("userId"));
        pMap.put("passwd",reqMap.get("userPw"));

        Map<String, Object> result = cLoginService.loginProcess(response, pMap);
        log.info("### loginProcess result: {}", result);

        String accessToken = StringUtils.nullToBlank(result.get("accessToken"));

        ResLoginTestDTO resLoginTestDTO = new ResLoginTestDTO();
        resLoginTestDTO.setAccessToken(accessToken); // <--- 중요!

        return ResponseEntity.ok().body(resLoginTestDTO);
    }
}