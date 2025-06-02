package com.ssg.pjt.bo.web.dashboard.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.web.dashboard.service.DashboardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public ModelAndView dashboard() throws Exception {
        ModelAndView mav = new ModelAndView("pages/dashboard/dashboard");

        return mav;
    }

    /**
     * 목록 조회
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/api/1.0.0/test/getDataTableExampleList")
    public Map<String, Object> getDataTableExampleList(@RequestParam Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        int records                 = dashboardService.getDataTableExampleCnt();
        List<MenuMasterDTO> list    = dashboardService.getDataTableExampleList(params);

        result.put("records",   records);
        result.put("rows",      list);

        return result;
    }

}
