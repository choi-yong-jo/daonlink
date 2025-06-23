package com.ssg.pjt.bo.web.sysManage.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.SrchMenuDTO;
import com.ssg.pjt.bo.menu.service.MenuService;
import com.ssg.pjt.bo.web.sysManage.service.MenuManageService;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Slf4j
@Controller
@RequestMapping(value = "/view/sysManage/menuManage")
public class MenuManageController {

    @Autowired
    private MenuManageService menuManageService;

    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/page" )
    public ModelAndView viewPage() throws Exception {
        ModelAndView mav = new ModelAndView("pages/sysManage/menuManage");

        return mav;
    }


    @PostMapping("/create")
    public ResponseEntity<CommonResponse<MenuMasterDTO>> createMenu(
            @RequestBody MenuMasterDTO menuMasterDTO,  HttpServletRequest request)
    {
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
        menuMasterDTO.setCrtrUuid(loginUser.getAdminUuid());
        menuMasterDTO.setModrUuid(loginUser.getAdminUuid());
        log.info("menuMasterDTO : {}", menuMasterDTO);
        MenuMasterDTO createdMenu = menuManageService.createMenu(menuMasterDTO);
        return ResponseUtil.ok(createdMenu);
    }

    @PostMapping("/update")
    public ResponseEntity<CommonResponse<MenuMasterDTO>> updateMenu(
            @RequestBody MenuMasterDTO menuMasterDTO,  HttpServletRequest request
    ) {
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
        menuMasterDTO.setModrUuid(loginUser.getAdminUuid());
        log.info("menuMasterDTO : {}", menuMasterDTO);

        MenuMasterDTO updatedMenu = menuManageService.updateMenu(menuMasterDTO);
        return ResponseUtil.ok(updatedMenu);
    }

    @PostMapping("/delete")
    public ResponseEntity<CommonResponse<Void>> deleteMenu(
            @RequestParam String menuCd
    ) {
        menuManageService.deleteMenu(menuCd);
        return ResponseUtil.ok(null);
    }

    @PostMapping("/detail")
    public ResponseEntity<CommonResponse<MenuMasterDTO>> getMenuDetail(
            @RequestParam String menuCd
    ) {
        MenuMasterDTO menuDetail = menuManageService.getMenuByCode(menuCd);
        return ResponseUtil.ok(menuDetail);//
    }

    @PostMapping("/tree")
    public ResponseEntity<CommonResponse<List<MenuMasterDTO>>> getMenuTree() {
        List<MenuMasterDTO> menuTree = menuManageService.getMenuTree();
        return ResponseUtil.ok(menuTree);
    }

    @PostMapping("/search")
    public ResponseEntity<CommonResponse<List<MenuMasterDTO>>> searchMenu(@RequestBody SrchMenuDTO searchCriteria) {
        List<MenuMasterDTO> searchResults = menuManageService.searchMenu(searchCriteria);
        return ResponseUtil.ok(searchResults);
    }
}
