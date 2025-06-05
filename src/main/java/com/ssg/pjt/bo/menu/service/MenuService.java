package com.ssg.pjt.bo.menu.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.springframework.stereotype.Service;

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
    public List<MenuMasterDTO> getMenuList(Map<String, Object> pMap);

}
