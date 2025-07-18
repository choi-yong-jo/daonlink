package com.ssg.pjt.platform.backoffice.menu.service.impl;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.MenuMapper;
import com.ssg.pjt.platform.backoffice.menu.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    MenuMapper menuMapper;

    /**
     * 메뉴조회
     */
    @Override
    public List<MenuMasterDTO> getMenuList(Map<String, Object> pMap) {
        return menuMapper.selectMenuList(pMap);
    }
}
