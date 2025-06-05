package com.ssg.pjt.bo.web.comm.service;

import com.ssg.pjt.biz.dto.CommonCodeDTO;

import java.util.List;
import java.util.Map;

public interface CommonService {

    List<CommonCodeDTO> getCommonCodeList(Map<String, Object> params) throws Exception;

}
