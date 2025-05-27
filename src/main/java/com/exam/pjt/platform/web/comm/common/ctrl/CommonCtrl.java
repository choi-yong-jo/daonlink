package com.exam.pjt.platform.web.comm.common.ctrl;


import com.exam.pjt.core.utils.logs.LogUtils;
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
public class CommonCtrl  {

    /**
     *
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/index" )
    public String index(HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCtrl.class, "index");

        log.info("**************** " + sOperation);
        return "pages/login";
    }

}
