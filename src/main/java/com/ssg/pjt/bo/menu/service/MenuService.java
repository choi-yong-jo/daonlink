package com.ssg.pjt.bo.menu.service;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import java.util.List;
import java.util.Map;

@Service
public interface MenuService {

    /**
     * 메뉴조회
     *
     * @param pMap
     * @return
     */
    public List<MenuMasterDTO> getMenuList(HttpServletResponse response, Map<String, Object> pMap);

}
