package com.ssg.pjt.bo.menu.mapper;

import java.util.HashMap;
import java.util.List;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Mapper
@Component
public interface MenuMapper {
    List<MenuMasterDTO> selectMenuList(HashMap<String, Object> param);
}
