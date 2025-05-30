package com.ssg.pjt.biz.jdbc.postgresql.mapper.dashboard;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DashboardMapper {

    List<MenuMasterDTO> selectMenuMList();

}
