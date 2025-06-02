package com.ssg.pjt.bo.web.dashboard.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import java.util.List;
import java.util.Map;

public interface DashboardService {

    public int getDataTableExampleCnt() throws Exception;

    public List<MenuMasterDTO> getDataTableExampleList(Map<String, Object> params) throws Exception;

}
