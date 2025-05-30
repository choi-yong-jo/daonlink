package com.ssg.pjt.bo.web.dashboard.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/**
 * 데쉬보드 컨트롤러
 * CommonCtrl
 */
@Slf4j
@Controller
public class DashboardCtrl {

    /**
     *
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/dashboard" )
    public ModelAndView dashboard() throws Exception {
        ModelAndView mav = new ModelAndView("pages/dashboard/dashboard");

        return mav;
    }

}
