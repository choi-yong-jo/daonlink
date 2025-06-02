package com.ssg.pjt.bo.menu.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.menu.dto.ReqMenuDTO;
import com.ssg.pjt.bo.menu.dto.ResMenuDTO;
import com.ssg.pjt.bo.menu.service.MenuService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/api/1.0.0/menu")
public class MenuController{
    
    @Autowired
    private final MenuService cMenuService;

    @Operation(summary = "메뉴", description = "메뉴")
    @PostMapping("/list")
    @ResponseBody
    public ResponseEntity<ResMenuDTO> menuList(
            @RequestBody ReqMenuDTO menuDto,
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session) throws Exception {


        log.info("### 메뉴list 요청: {}", menuDto);

        // if (StringUtils.isBlank(loginDto.getSUserId()) || StringUtils.isBlank(loginDto.getSUserPw())) {
        //     throw new ValidationCheckException(ResultCode.E9100, "아이디 또는 비밀번호가 비어 있습니다.");
        // }

        Map<String, Object> pMap = new HashMap<>();
        // pMap.put("loginId", loginDto.getSUserId());
        // pMap.put("passwd", loginDto.getSUserPw());

        List<MenuMasterDTO> result = cMenuService.getMenuList(response, pMap);

        log.info("### 메뉴list 결과: {}", result);
        
        ResMenuDTO res = new ResMenuDTO();
        res.setResultCode("0000");
        res.setResultMsg("성공");
        res.setResultData(result);
        return ResponseEntity.ok(res);
    }
}