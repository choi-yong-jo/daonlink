package com.ssg.pjt.platform.backoffice.web.sysManage.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.SrchMenuDTO;

import java.util.List;

public interface MenuManageService {
    // 새로 추가된 메서드들
    MenuMasterDTO createMenu(MenuMasterDTO menuMasterDTO);
    MenuMasterDTO updateMenu(MenuMasterDTO menuMasterDTO);
    void deleteMenu(String menuCd);
    MenuMasterDTO getMenuByCode(String menuCd);
    List<MenuMasterDTO> getMenuTree();
    List<MenuMasterDTO> searchMenu(SrchMenuDTO searchCriteria);
}
