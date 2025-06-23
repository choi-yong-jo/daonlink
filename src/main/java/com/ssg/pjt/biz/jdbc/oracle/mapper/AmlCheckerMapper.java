package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.ResAmlCheckerDTO;
import com.ssg.pjt.biz.dto.ResAmlCheckerListDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface AmlCheckerMapper {

    /**
     * AML Checker API (KYC 대상 조회) - 단건 조회
     */
    List<ResAmlCheckerDTO> selectAmlChecker(Map<String, Object> param);


}
