package com.daon.pjt.platform.api.bo.system.menumanagement.controller;

import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.config.api.dto.ResponseDto;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqMenuAllTreeDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqRemoveMenuDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqSaveMenuDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.res.ResMenuAllTreeDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.service.MenuManagementService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
            @Valid @RequestBody ReqMenuAllTreeDTO cReqMenuAllTreeDTO ) throws Exception {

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
            , @Valid @RequestBody ReqSaveMenuDTO cReqSaveMenuDTO) throws Exception  {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return cMenuManagementService.saveMenu( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveMenuDTO );
    }

    /**
     * 메뉴 저장
     * @param request
     * @param cReqRemoveMenuDTO
     */
    @Operation(summary = "[메뉴 삭제]", description = "")
    @PostMapping("/removeMenu")
    public ResponseDto removeMenu(HttpServletRequest request
            , @Valid @RequestBody ReqRemoveMenuDTO cReqRemoveMenuDTO) throws Exception  {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return cMenuManagementService.removeMenu( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveMenuDTO );
    }
}