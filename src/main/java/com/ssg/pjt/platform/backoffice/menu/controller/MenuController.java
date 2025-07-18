package com.ssg.pjt.platform.backoffice.menu.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.platform.backoffice.menu.service.MenuService;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
public class MenuController{

    @Autowired
    private MenuService menuService;

    /**
     * LNB 메뉴 조회
     * @return
     * @throws Exception
     */
    @PostMapping("/api/bo/menu/adminAuthMenulist")
    @ResponseBody
    public ResponseEntity<CommonResponse<List<MenuMasterDTO>>> adminAuthMenulist(HttpServletRequest request) throws Exception {
        AdminMstDTO adminMstDTO = CookieUtils.getLoginUserInfo(request);

        Map<String, Object> pMap = new HashMap<>();
        pMap.put("srchAdminUuid", StringUtils.nullToBlank(adminMstDTO.getAdminUuid()));

        List<MenuMasterDTO> result = menuService.getMenuList(pMap);

        return ResponseUtil.ok(result);
    }
}