package com.ssg.pjt.bo.menu.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.menu.service.MenuService;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RequestParam;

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
    @PostMapping("/api/bo/menu/list")
    @ResponseBody
    public ResponseEntity<CommonResponse<List<MenuMasterDTO>>> menuList() throws Exception {
        Map<String, Object> pMap = new HashMap<>();

        List<MenuMasterDTO> result = menuService.getMenuList(pMap);

        return ResponseUtil.ok(result);
    }
}