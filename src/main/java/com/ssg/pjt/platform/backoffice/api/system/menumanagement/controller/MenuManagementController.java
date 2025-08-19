package com.ssg.pjt.platform.backoffice.api.system.menumanagement.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.core.config.api.dto.ApiResult;
import com.ssg.pjt.core.config.api.dto.ResponseDto;
import com.ssg.pjt.core.config.api.handler.ApiResponse;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.service.MenuManagementService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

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
@RequestMapping(value = "/api/menuMng")
public class MenuManagementController {

    private final MenuManagementService cMenuManagementService;
    /**
     * 메뉴 트리구조 조회
     * @param cReqMenuAllTreeDTO
     * @return
     */
    @Operation(summary = "[메뉴 트리구조 조회]", description = "")
    @PostMapping("/getMenuTreeList")
    public ResMenuAllTreeDTO getMenuTreeList(
            @Valid @RequestBody ReqMenuAllTreeDTO cReqMenuAllTreeDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {

        return cMenuManagementService.getMenuTreeList( cReqMenuAllTreeDTO );
    }

    /**
     * 메뉴 저장
     * @param request
     * @param cReqSaveMenuDTO
     */
    @Operation(summary = "[메뉴 저장]", description = "")
    @PostMapping("/saveMenu")
    public ResponseDto saveMenu(HttpServletRequest request
            , @Valid @RequestBody ReqSaveMenuDTO cReqSaveMenuDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO  ) throws Exception  {

        cMenuManagementService.saveMenu( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveMenuDTO );

        return ResponseDto.builder().build();
    }

    /**
     * 메뉴 저장
     * @param request
     * @param cReqRemoveMenuDTO
     */
    @Operation(summary = "[메뉴 삭제]", description = "")
    @PostMapping("/removeMenu")
    public ResponseDto removeMenu(HttpServletRequest request
            , @Valid @RequestBody ReqRemoveMenuDTO cReqRemoveMenuDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO  ) throws Exception  {

        cMenuManagementService.removeMenu( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveMenuDTO );

        return ResponseDto.builder().build();
    }
}