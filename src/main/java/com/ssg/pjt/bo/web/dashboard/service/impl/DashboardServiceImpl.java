package com.ssg.pjt.bo.web.dashboard.service.impl;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.jdbc.postgresql.mapper.dashboard.DashboardMapper;
import com.ssg.pjt.bo.web.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DashboardServiceImpl implements DashboardService {

    //@Autowired
    //DashboardMapper dashboardMapper;

    @Override
    public List<MenuMasterDTO> getDataTableExampleList() throws Exception {
        return null;//dashboardMapper.selectMenuMList();
    }

}
