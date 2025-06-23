package com.ssg.pjt.bo.web.dashboard.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.web.dashboard.service.DashboardService;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.ExcelUtils;
import com.ssg.pjt.core.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.*;

/**
 * 데쉬보드 컨트롤러
 * CommonCtrl
 */
@Slf4j
@Controller
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/dashboard" )
    public ModelAndView dashboard(HttpServletRequest request) throws Exception {
        ModelAndView mav = new ModelAndView();

        mav.getModel();

        return new ModelAndView("pages/dashboard/dashboard");
    }

    /**
     * 목록 조회
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/test/getDataTableExampleList")
    public Map<String, Object> getDataTableExampleList(@RequestParam Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        int records                 = dashboardService.getDataTableExampleCnt();
        List<MenuMasterDTO> list    = dashboardService.getDataTableExampleList(params);

        result.put("records",   records);
        result.put("rows",      list);

        return result;
    }

    /**
     * 엑셀 다운로드
     * @return
     * @throws Exception
     */
    @RequestMapping(value = "/api/1.0.0/test/getDataTableExampleListExcel")
    public void getDataTableExampleListExcel(HttpServletResponse response, @RequestParam Map<String, Object> params) throws Exception {
        String[] columns  = {"메뉴코드", "메뉴명", "상위 메뉴 코드", "메뉴 설명", "메뉴URL", "메뉴깊이"};

        // 배열을 List<String>으로 변환
        List<String> headers  = Arrays.asList(columns);

        Map<String, String> headerToDbMap = new LinkedHashMap<>();
        headerToDbMap.put("메뉴코드","MENU_CODE");
        headerToDbMap.put("메뉴명", "MENU_NM");
        headerToDbMap.put("상위 메뉴 코드", "UPPER_MENU_CD");
        headerToDbMap.put("메뉴 설명", "MENU_DESC");
        headerToDbMap.put("메뉴URL", "MENU_URL");
        headerToDbMap.put("메뉴깊이", "MENU_DEPT");

        List<Map<String, Object>> dtoList    = dashboardService.getDataTableExampleListExcel(params);

        ExcelUtils.createExcel("테스트", "sheet1", headers, headerToDbMap, dtoList, response);
    }

}
