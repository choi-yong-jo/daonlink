package com.exam.pjt.platform.api.common.login;

import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.ValidationCheckException;
import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.platform.api.common.login.service.LoginService;
import com.exam.pjt.platform.toyota.dto.login.ReqLoginDTO;
import com.exam.pjt.platform.toyota.dto.login.ReqLoginTestDTO;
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
            @RequestBody ReqLoginTestDTO loginDto,
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session) throws Exception {


        log.info("### 로그인 요청: {}", loginDto);

        if (StringUtils.isBlank(loginDto.getSUserId()) || StringUtils.isBlank(loginDto.getSUserPw())) {
            throw new ValidationCheckException(ResultCode.E9100, "아이디 또는 비밀번호가 비어 있습니다.");
        }

        Map<String, Object> pMap = new HashMap<>();
        pMap.put("loginId", loginDto.getSUserId());
        pMap.put("passwd", loginDto.getSUserPw());

        Map<String, Object> result = cLoginService.loginProcess(response, pMap);
        String accessToken = StringUtils.nullToBlank(result.get("accessToken"));

        ResLoginTestDTO res = new ResLoginTestDTO();
        res.setAccessToken(accessToken);
        res.setResultCode("0000");
        res.setResultMsg("성공");

        return ResponseEntity.ok(res);
    }
}