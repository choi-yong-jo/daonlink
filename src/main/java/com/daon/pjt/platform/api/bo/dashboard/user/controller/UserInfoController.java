package com.daon.pjt.platform.api.bo.dashboard.user.controller;

import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveAdminPwDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.req.ReqSaveUserInfoDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResAdminPwSaveDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoDetailDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.dto.res.ResUserInfoSaveDTO;
import com.daon.pjt.platform.api.bo.dashboard.user.service.UserInfoService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.daon.pjt.core.utils.RequestUtils.getAdminUuidFromRequestHeader;

/**
 * UserInfoController.java
 * 사용자 > 사용자 정보 변경 화면용 api Controller
 *
 * @author 황인휘
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-21	황인휘				최초 작성 - Sample 코드
 *   2025-10-21	강석원				비즈니스 로직 추가
 * </pre>
 * @since 2025-10-21
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiUserInfoController")
@RequestMapping(value = "/api/userInfo")
public class UserInfoController {

    private final UserInfoService userInfoService;

    /**
     * 사용자 정보  > 상세 조회
     * 파라미터는 없고, 세션에서 사용자UUID를 가져와 처리한다.
     *
     * @return
     */
    @PostMapping(value = "/getUserInfoDetail")
    @Operation(summary = "사용자 정보 상세 조회", description = "")
    public ResUserInfoDetailDTO getUserInfoDetail(HttpServletRequest request) throws Exception {
        return userInfoService.getUserInfoDetail(getAdminUuidFromRequestHeader(request));
    }

    /**
     * 사용자 정보 > 수정
     * adminUuid는 세션에서 가져와 처리 하도록 한다.
     *
     * @param reqSaveUserInfoDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "사용자 정보 등록 및 수정", description = "")
    @PostMapping(value = "/saveUserInfo")
    public ResUserInfoSaveDTO saveUserInfo(@Valid @RequestBody ReqSaveUserInfoDTO reqSaveUserInfoDTO,
                                           HttpServletRequest request) throws Exception {
        return userInfoService.saveUserInfo(getAdminUuidFromRequestHeader(request), reqSaveUserInfoDTO);
    }

    /**
     * 사용자 정보 > 비밀번호 > 수정
     * adminUuid는 세션에서 가져와 처리 하도록 한다.
     *
     * @param reqSaveAdminPwDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "사용자 비밀번호 등록 및 수정", description = "")
    @PostMapping(value = "/saveAdminPw")
    public ResAdminPwSaveDTO saveAdminPw(@Valid @RequestBody ReqSaveAdminPwDTO reqSaveAdminPwDTO,
                                         HttpServletRequest request) throws Exception {
        return userInfoService.saveAdminPw(getAdminUuidFromRequestHeader(request), reqSaveAdminPwDTO);
    }
}
