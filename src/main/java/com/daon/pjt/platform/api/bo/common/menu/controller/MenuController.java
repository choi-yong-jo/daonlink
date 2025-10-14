package com.daon.pjt.platform.api.bo.common.menu.controller;

import com.daon.pjt.biz.common.menu.dto.BizMenuDTO;
import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.platform.api.bo.common.menu.dto.ResAuthMenuDTO;
import com.daon.pjt.platform.api.bo.common.menu.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * MenuController.java
 * Backoffice Lnb Menu 관련 API Controller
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
@RestController(value = "BackOfficeApiMenuController")
@RequestMapping(value = "/api/common/menu")
public class MenuController {

    private final MenuService menuService;

    /**
     * LNB 메뉴 조회
     * @return
     * @throws Exception
     */
    @PostMapping("/mainMenuList")
    @Operation(summary = "LNB 메뉴 목록 조회", description = "LNB 메뉴 목록 조회")
    public ResAuthMenuDTO mainMenuList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            ) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );

        // LNB 메뉴 목록 조회
        List<BizMenuDTO> rsBizMenuList = menuService.getMenuList( cApiHeaderDTO.getHdrAdminUuid() );

        return ResAuthMenuDTO.builder()
                .menuList( rsBizMenuList )
                .build();
    }
}
