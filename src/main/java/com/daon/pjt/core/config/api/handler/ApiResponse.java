package com.daon.pjt.core.config.api.handler;

import com.daon.pjt.biz.common.localemessage.BizLocaleMessage;
import com.daon.pjt.core.config.api.dto.ApiResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;



@Slf4j
@RequiredArgsConstructor
public class ApiResponse {

    private final BizLocaleMessage bizLocaleMessage;

    /**
     * API Response 공통 함수
     * @return
     * @throws Exception
     */
    public static ResponseEntity<Object> response ( HttpStatus httpStatus, String pCode, String pMsg, Object Data )
    {
        return new ResponseEntity<Object>(
                ApiResult.builder()
                        .httpStatus( httpStatus.value() )
                        .resultCode( pCode)
                        .resultMsg( pMsg )
                        .data( Data )
                        .build()
                , new HttpHeaders(), httpStatus );
    }



}
