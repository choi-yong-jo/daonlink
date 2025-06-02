package com.ssg.pjt.bo.web.comm.common.ctrl;

import com.ssg.pjt.bo.web.comm.common.ctrl.CommonCtrl;
import com.ssg.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 공통 컨트롤러
 * CommonCtrl
 */
@Slf4j
@Controller
public class DashboardCtrl {

    /**
     *
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/dashboard1111" )
    public String dashboard(HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCtrl.class, "dashboard");

        log.info("**************** " + sOperation);
        return "pages/dashboard/dashboard";
    }

}
