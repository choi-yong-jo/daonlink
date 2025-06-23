package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.service.AmlQueryResponseService;
import com.ssg.pjt.api.dto.ResAmlQueryResponseDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AmlQueryResponseMapper;
import io.swagger.v3.oas.models.media.XML;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;


import static org.apache.poi.openxml4j.opc.ContentTypes.XML;

@Slf4j
@Service
public class AmlQueryResponseServiceImpl implements AmlQueryResponseService {

    @Autowired
    AmlQueryResponseMapper amlQueryResponseMapper;

    /**
     * WLF(WatchList Filtering) 조회
     */
    @Override
    public List<ResAmlQueryResponseDTO> getWatchListFilteringList(Map<String, Object> param) {
        return amlQueryResponseMapper.selectWatchListFilteringList(param);
    }

    /**
     * RA(Risk Assessment) 조회
     */
    @Override
    public List<ResAmlQueryResponseDTO> getRiskAssessmentList(Map<String, Object> param) {
        return amlQueryResponseMapper.selectRiskAssessmentList(param);
    }

    /**
     * AML 인증 결과 조회
     */
    @Override
    public List<ResAmlQueryResponseDTO> getAmlAuthResultList(Map<String, Object> param) {
        return amlQueryResponseMapper.selectAmlAuthResultList(param);
    }

    /**
     * AML KYC 인증 등록요청 ( INC -> AML )
     */
    @Override
    public List<ResAmlQueryResponseDTO> getAmlKycAuthRegister(Map<String, Object> param) throws IOException {

        // http://openapi.seoul.go.kr:8088/sample/xml/CardSubwayStatsNew/1/5/20220301

        StringBuilder urlBuilder = new StringBuilder("http://openapi.seoul.go.kr:8088"); /*URL*/
        urlBuilder.append("/" +  URLEncoder.encode("sample","UTF-8") ); /*인증키 (sample사용시에는 호출시 제한됩니다.)*/
        urlBuilder.append("/" +  URLEncoder.encode("xml","UTF-8") ); /*요청파일타입 (xml,xmlf,xls,json) */
        urlBuilder.append("/" + URLEncoder.encode("CardSubwayStatsNew","UTF-8")); /*서비스명 (대소문자 구분 필수입니다.)*/
        urlBuilder.append("/" + URLEncoder.encode("1","UTF-8")); /*요청시작위치 (sample인증키 사용시 5이내 숫자)*/
        urlBuilder.append("/" + URLEncoder.encode("5","UTF-8")); /*요청종료위치(sample인증키 사용시 5이상 숫자 선택 안 됨)*/

        // 상위 5개는 필수적으로 순서바꾸지 않고 호출해야 합니다.

        // 서비스별 추가 요청 인자이며 자세한 내용은 각 서비스별 '요청인자'부분에 자세히 나와 있습니다.
        urlBuilder.append("/" + URLEncoder.encode("20220301","UTF-8")); /* 서비스별 추가 요청인자들*/

        URL url = new URL(urlBuilder.toString());
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
//        conn.setRequestProperty("Content-type", "application/xml");
        conn.setRequestProperty("Content-type", "application/json");
        conn.setDoOutput(true);

        log.info("Response code: " + conn.getResponseCode()); /* 연결 자체에 대한 확인이 필요하므로 추가합니다.*/
        BufferedReader rd;

        // 서비스코드가 정상이면 200~300사이의 숫자가 나옵니다.
        if(conn.getResponseCode() >= 200 && conn.getResponseCode() <= 300) {
            rd = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
        } else {
            rd = new BufferedReader(new InputStreamReader(conn.getErrorStream(), "UTF-8"));
        }

        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = rd.readLine()) != null) {
            log.info("line ::: " + line.toString()  );
            sb.append(line);
        }
        rd.close();
        conn.disconnect();
        log.info("sb ::: " + sb.toString());

//
//         JSONObject xmlJSONObj = XML.toJSONObject(sb.toString());
//        String jsonPrettyPrintString = xmlJSONObj.toString(INDENT_FACTOR);
//        log.info(jsonPrettyPrintString);


        return amlQueryResponseMapper.selectAmlKycAuthRegister(param);
    }




}
