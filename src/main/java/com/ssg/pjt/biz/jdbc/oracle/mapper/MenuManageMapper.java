package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.SrchMenuDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

@Mapper
@Component
public interface MenuManageMapper {

    List<MenuMasterDTO> selectMenuList(SrchMenuDTO searchCriteria);
    // 새로 추가된 메서드들
    void insertMenu(MenuMasterDTO menuMasterDTO);
    void updateMenu(MenuMasterDTO menuMasterDTO);
    void deleteMenu(String menuCd);
    MenuMasterDTO selectMenuByCode(String menuCd);
    String selectNextMenuUpperCode();
    String selectNextMenuCode(String upperCode);
    String selectUpperMenuUuid(String upperCode);
    Integer selectNextMenuUpperSeq();
    Integer selectNextMenuSeq(String upperCode);
}
