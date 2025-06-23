package com.ssg.pjt.bo.web.comm.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.bo.web.comm.service.CommonService;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
public class CommonController {

    @Autowired
    private CommonService commonService;

    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/commons/commonHtml" )
    public ModelAndView commonHtml(HttpServletRequest request) throws Exception {
        ModelAndView mav = new ModelAndView();

        mav.getModel();

        return new ModelAndView("pages/commons/component_button");
    }

    /**
     * 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/view/commons/componentInput" )
    public ModelAndView componentInput(HttpServletRequest request) throws Exception {
        ModelAndView mav = new ModelAndView();

        mav.getModel();

        return new ModelAndView("pages/commons/component_input");
    }

    /**
     * 제공된 파라미터를 기반으로 공통 코드 목록을 가져옵니다.
     * 이 메서드는 CommonService와 상호작용하여 필요한 데이터를 가져오며,
     * 해당 공통 코드 목록을 포함하는 맵 형태로 반환합니다.
     *
     * @param params 공통 코드 목록을 조회하는 데 필요한 파라미터를 포함하는 맵
     * @return 공통 코드 목록이 "rows"라는 키로 포함된 맵
     * @throws Exception 공통 코드 조회 과정에서 오류가 발생한 경우
     */
    @ResponseBody
    @RequestMapping(value = "/common/getCommonCodeList")
    public Map<String, Object> getCommonCodeList(@RequestBody Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        List<CommonCodeDTO> list    = commonService.getCommonCodeList(params);

        result.put("rows",  list);

        return result;
    }

    /**
     * Retrieves the logged-in user information based on the request.
     *
     * @param request the HTTP request containing the user's authentication information
     * @return a ResponseEntity containing a CommonResponse of type AdminMstDTO with the login user information
     * @throws Exception if an error occurs during retrieval of user information
     */
    @RequestMapping(value = "/common/getLoginUserInfo")
    public ResponseEntity<CommonResponse<AdminMstDTO>> getLoginUserInfo(HttpServletRequest request) throws Exception {
        return ResponseUtil.ok(CookieUtils.getLoginUserInfo(request));
    }

}
