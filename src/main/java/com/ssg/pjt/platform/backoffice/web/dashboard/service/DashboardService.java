package com.ssg.pjt.platform.backoffice.web.dashboard.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import java.util.List;
import java.util.Map;

public interface DashboardService {

    /**
     * 목록 총 카운트
     * @return
     * @throws Exception
     */
    public int getDataTableExampleCnt() throws Exception;

    /**
     * 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    public List<MenuMasterDTO> getDataTableExampleList(Map<String, Object> params) throws Exception;

    /**
     * 엑셀용 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getDataTableExampleListExcel(Map<String, Object> params) throws Exception;

}
