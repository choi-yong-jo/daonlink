package com.ssg.pjt.platform.backoffice.menu.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface MenuService {

    /**
     * LNB 메뉴 조회
     * @param pMap
     * @return
     */
    List<MenuMasterDTO> getMenuList(Map<String, Object> pMap);
}
