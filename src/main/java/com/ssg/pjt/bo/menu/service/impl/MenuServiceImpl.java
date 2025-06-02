package com.ssg.pjt.bo.menu.service.impl;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ssg.pjt.bo.menu.service.MenuService;
import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.menu.mapper.MenuMapper;

import java.util.HashMap;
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
    public List<MenuMasterDTO> getMenuList(HttpServletResponse response, Map<String, Object> pMap) {

        HashMap<String, Object> param = new HashMap<String, Object>();

        List<MenuMasterDTO> list = menuMapper.selectMenuList(param);

        return list;
    }

}
