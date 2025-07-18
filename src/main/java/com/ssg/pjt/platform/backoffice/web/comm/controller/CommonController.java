package com.ssg.pjt.platform.backoffice.web.comm.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.platform.backoffice.web.comm.service.CommonService;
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

    /**
     * 화면 권한별 버튼 YN 여부 조회
     * @param params
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/common/getPageAuthBtnYn")
    public AuthMenuMppDTO getPageAuthBtnYn(HttpServletRequest request, @RequestBody Map<String, Object> params) throws Exception {
        return commonService.getPageAuthBtnYn(request, params);
    }

}
