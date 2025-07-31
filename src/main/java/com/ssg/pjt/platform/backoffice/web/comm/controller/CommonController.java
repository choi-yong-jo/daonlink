package com.ssg.pjt.platform.backoffice.web.comm.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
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

import java.util.Map;

@Slf4j
@Controller
public class CommonController {

    @Autowired
    private CommonCodeService commonService;

    /**
     * commonHtml 화면 호출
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
     * componentInput 화면 호출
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
     * 요청에 따라 로그인된 사용자 정보를 검색합니다.
     *
     * @param request 사용자 인증 정보가 포함된 HTTP 요청
     * @return 로그인 사용자 정보가 포함된 AdminMstDTO 유형의 CommonResponse를 포함하는 ResponseEntity
     * @throws Exception 정보 검색 중 오류 발생 시 예외 발생
     */
    @RequestMapping(value = "/common/getLoginUserInfo")
    public ResponseEntity<CommonResponse<AdminMstDTO>> getLoginUserInfo(HttpServletRequest request) throws Exception {
        return ResponseUtil.ok(CookieUtils.getLoginUserInfo(request));
    }
//
//    /**
//     * 화면 권한별 버튼 YN 여부 조회
//     * @param params
//     * @return
//     * @throws Exception
//     */
//    @ResponseBody
//    @RequestMapping(value = "/common/getPageAuthBtnYn")
//    public AuthMenuMppDTO getPageAuthBtnYn(HttpServletRequest request, @RequestBody Map<String, Object> params) throws Exception {
//        return commonService.getPageAuthBtnYn(request, params);
//    }

}
