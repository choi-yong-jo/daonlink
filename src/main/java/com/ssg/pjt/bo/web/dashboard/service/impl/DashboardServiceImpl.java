package com.ssg.pjt.bo.web.dashboard.service.impl;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.jdbc.postgresql.mapper.dashboard.DashboardMapper;
import com.ssg.pjt.bo.web.dashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class DashboardServiceImpl implements DashboardService {

    @Autowired
    DashboardMapper dashboardMapper;

    /**
     * 목록 총 카운트
     * @return
     * @throws Exception
     */
    @Override
    public int getDataTableExampleCnt() throws Exception {
        return dashboardMapper.selectMenuMCount();
    }

    /**
     * 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    @Override
    public List<MenuMasterDTO> getDataTableExampleList(Map<String, Object> params) throws Exception {
        return dashboardMapper.selectMenuMList(params);
    }

    /**
     * 엑셀용 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    @Override
    public List<Map<String, Object>> getDataTableExampleListExcel(Map<String, Object> params) throws Exception {
        return dashboardMapper.selectMenuMListExcel(params);
    }

}
