package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

@Mapper
@Component
public interface MenuMapper {

    /**
     * LNB 메뉴 조회
     * @param param
     * @return
     */
    List<MenuMasterDTO> selectMenuList(HashMap<String, Object> param);
}
