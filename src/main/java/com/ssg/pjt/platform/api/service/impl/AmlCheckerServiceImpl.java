package com.ssg.pjt.platform.api.service.impl;

import com.ssg.pjt.platform.api.dto.ReqAmlCheckerDTO;
import com.ssg.pjt.biz.dto.ResAmlCheckerDTO;
import com.ssg.pjt.platform.api.service.AmlCheckerService;
import com.ssg.pjt.biz.dto.ResAmlCheckerListDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AmlCheckerMapper;
import com.ssg.pjt.core.utils.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class AmlCheckerServiceImpl implements AmlCheckerService {

    @Autowired
    AmlCheckerMapper amlCheckerMapper;


    /**
     * AML Checker API (KYC 대상 조회) - 단건 조회
     */
    @Override
    public List<ResAmlCheckerDTO> getAmlChecker(ReqAmlCheckerDTO param) {

        Map<String, Object> pMap = new HashMap<>();
        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        log.info("AML Checker 파라미터: {}", pMap);

        return amlCheckerMapper.selectAmlChecker(pMap);
    }


    /**
     * AML Checker API (KYC 대상 조회) - 리스트 조회
     */
    @Override
    public ResAmlCheckerListDTO getAmlCheckerList(List<ReqAmlCheckerDTO> parmList) {

        List<ResAmlCheckerDTO> resultList = new ArrayList<>();

        for(ReqAmlCheckerDTO reqDto : parmList){
            Map<String, Object> pMap = new HashMap<>();

            pMap.put("apiKey", reqDto.getApiKey());
//            pMap.put("token", reqDto.getToken());
            pMap.put("bnkCd", reqDto.getBnkCd());
            pMap.put("accNo", reqDto.getAccNo());
            pMap.put("bizNo", reqDto.getBizNo());

            log.info("AML Checker 요청 파라미터: {}", pMap);

            List<ResAmlCheckerDTO> singleResult = amlCheckerMapper.selectAmlChecker(pMap);

            if (singleResult != null && !singleResult.isEmpty()) {
                // 각 결과 객체에 토큰, 팝업URL 생성

                for (ResAmlCheckerDTO resultItem : singleResult) {
                    // 1. 개별 토큰 생성
                    String individualToken = generateIndividualToken(reqDto, resultItem);

                    // 2. 팝업 URL 생성

                    resultItem.setToken(individualToken);
                }

                resultList.addAll(singleResult);


            }
        }

        log.info("AML Checker 총 응답 건수: {}", resultList.size());

        return ResAmlCheckerListDTO.builder()
                .resultCd(HttpStatus.OK)
                .resultMsg(HttpStatus.OK.toString())
                .data(resultList)
                .build();

    }


    /***
     *  개별 토큰 생성
     */
    private String generateIndividualToken(ReqAmlCheckerDTO reqDto, ResAmlCheckerDTO resDto) {

        try{
            // 개별 토큰 subject 생성
            String subject = resDto.getUuid();

            // 개별 토큰 payload 생성
            Map<String, Object> payload = new HashMap<>();
            payload.put("bnkCd", reqDto.getBnkCd());
            payload.put("accNo", reqDto.getAccNo());
            payload.put("bizNo", reqDto.getBizNo());

            // 개별 토큰 생성
            String token = JwtUtils.getAccessToken(subject, payload);

            log.info("개별 토큰 생성: subject={}, payload={}, token={}", subject, payload, token);

            // 토큰 검증
            logTokenValidation(token, reqDto, resDto);

            return token;

        } catch (Exception e) {
            log.error("개별 토큰 생성 실패: bnkCd={}, accNo={}", reqDto.getBnkCd(), reqDto.getAccNo(), e);
            throw new RuntimeException("토큰 생성에 실패했습니다", e);

        }

    }

    /***
     *  토큰 검증
     */
    private void logTokenValidation(String token, ReqAmlCheckerDTO reqDto, ResAmlCheckerDTO resDto) {

        try {
            log.info("==================== 토큰 검증 ====================");
            log.info("원본 데이터: bnkCd={}, accNo={}, bizNo={}",
                    reqDto.getBnkCd(),
                    reqDto.getAccNo(),
                    reqDto.getBizNo());

            log.info("토큰 정상 여부 확인: {}", JwtUtils.validateJwtToken(token));
            log.info("==================== 토큰 복원 ====================");
            log.info("UUID: {}", JwtUtils.getJwtTokenSubject(token));
            log.info("BANK_CD: {}", JwtUtils.getJwtTokenValue(token,"bnkCd"));
            log.info("ACCOUNT_NO: {}", JwtUtils.getJwtTokenValue(token,"accNo"));
            log.info("BIZ_NO: {}", JwtUtils.getJwtTokenValue(token,"bizNo"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }










    }
