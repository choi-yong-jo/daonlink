package com.ssg.pjt.bo.web.comm.controller;

import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.bo.web.comm.service.CommonService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
public class CommonController {

    @Autowired
    private CommonService commonService;

    /**
     * 공통 코드 목록 조회
     * @return
     * @throws Exception
     */
    @ResponseBody
    @RequestMapping(value = "/common/getCommonCodeList")
    public Map<String, Object> getCommonCodeList(@RequestBody Map<String, Object> params) throws Exception {
        Map<String, Object> result = new HashMap<>();

        List<CommonCodeDTO> list    = commonService.getCommonCodeList(params);

        result.put("rows",  list);

        return result;
    }

}
