package com.ssg.pjt.api.service;

import com.ssg.pjt.api.dto.ReqAmlCheckerDTO;
import com.ssg.pjt.biz.dto.ResAmlCheckerDTO;
import com.ssg.pjt.biz.dto.ResAmlCheckerListDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface AmlCheckerService {

    /**
     * AML Checker API (KYC 대상 조회) - 단건 조회
     */
    List<ResAmlCheckerDTO> getAmlChecker(ReqAmlCheckerDTO param);

    /**
     * AML Checker API (KYC 대상 조회) - 리스트 조회
     */
    ResAmlCheckerListDTO getAmlCheckerList(List<ReqAmlCheckerDTO> parmList);
}
