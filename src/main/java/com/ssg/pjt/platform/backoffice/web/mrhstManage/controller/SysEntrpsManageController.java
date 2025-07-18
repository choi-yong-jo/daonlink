package com.ssg.pjt.platform.backoffice.web.mrhstManage.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
@RequestMapping(value = "/view/mrhstManage/sysEntrpsManage")
public class SysEntrpsManageController {

    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/page" )
    public ModelAndView viewPage() throws Exception {
        ModelAndView mav = new ModelAndView("pages/mrhstManage/sysEntrpsManage");

        return mav;
    }

}
