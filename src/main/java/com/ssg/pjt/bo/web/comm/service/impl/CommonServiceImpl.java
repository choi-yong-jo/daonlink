package com.ssg.pjt.bo.web.comm.service.impl;

import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.bo.web.comm.mapper.CommonMapper;
import com.ssg.pjt.bo.web.comm.service.CommonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CommonServiceImpl implements CommonService {

    @Autowired
    CommonMapper commonMapper;

    @Override
    public List<CommonCodeDTO> getCommonCodeList(Map<String, Object> params) throws Exception {
        return commonMapper.selectCommonCodeList(params);
    }

}
