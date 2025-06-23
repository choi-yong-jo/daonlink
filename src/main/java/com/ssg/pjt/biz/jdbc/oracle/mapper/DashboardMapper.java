package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.MenuMasterDTO;

import java.util.List;
import java.util.Map;

public interface DashboardMapper {

    /**
     * 목록 총 카운트
     * @return
     */
    int selectMenuMCount();

    /**
     * 목록 조회
     * @param params
     * @return
     */
    List<MenuMasterDTO> selectMenuMList(Map<String, Object> params);

    /**
     * 엑셀용 목록 조회
     * @param params
     * @return
     */
    List<Map<String, Object>> selectMenuMListExcel(Map<String, Object> params);

}
