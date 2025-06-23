package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface MenuMapper {

    /**
     * LNB 메뉴 조회
     * @param param
     * @return
     */
    List<MenuMasterDTO> selectMenuList(Map<String, Object> param);
}
