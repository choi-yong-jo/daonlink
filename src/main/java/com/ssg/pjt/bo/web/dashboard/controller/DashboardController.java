package com.ssg.pjt.bo.web.dashboard.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.bo.web.dashboard.service.DashboardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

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
     *
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/dashboard" )
    public ModelAndView dashboard() throws Exception {
        ModelAndView mav = new ModelAndView("pages/dashboard/dashboard");

        List<MenuMasterDTO> list = dashboardService.getDataTableExampleList();
        mav.addObject("rows", list);

        return mav;
    }

}
