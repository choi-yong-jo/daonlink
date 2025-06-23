package com.ssg.pjt.bo.menu.service.impl;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.LoginMapper;
import com.ssg.pjt.biz.jdbc.oracle.mapper.MenuMapper;
import com.ssg.pjt.bo.menu.service.MenuService;
import com.ssg.pjt.core.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    MenuMapper menuMapper;

    /**
     * 메뉴조회
     */
    @Override
    public List<MenuMasterDTO> getMenuList(Map<String, Object> pMap) {
        HashMap<String, Object> param = new HashMap<>();
        return menuMapper.selectMenuList(param);
    }
}
