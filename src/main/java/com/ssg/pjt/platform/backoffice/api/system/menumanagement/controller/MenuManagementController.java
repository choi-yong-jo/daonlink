package com.ssg.pjt.platform.backoffice.api.system.menumanagement.controller;

import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.ResMenuManagementDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * MenuController.java
 * Backoffice Menu 관리 관련 API Controller
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiMenuManagementController")
@RequestMapping(value = "/api/menu")
public class MenuManagementController {

    /**
     * LNB 메뉴 조회
     * @return
     * @throws Exception
     */
    @PostMapping("/common/adminAuthMenulist")
    @Operation(summary = "LNB 메뉴 목록 조회", description = "LNB 메뉴 목록 조회")
    public ResMenuManagementDTO adminAuthMenulist(HttpServletRequest request) throws Exception {

        return ResMenuManagementDTO.builder().build();
    }
}