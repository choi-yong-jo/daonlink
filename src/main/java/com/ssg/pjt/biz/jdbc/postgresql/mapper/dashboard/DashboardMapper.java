package com.ssg.pjt.biz.jdbc.postgresql.mapper.dashboard;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface DashboardMapper {

    int selectMenuMCount();

    List<MenuMasterDTO> selectMenuMList(Map<String, Object> params);

}
