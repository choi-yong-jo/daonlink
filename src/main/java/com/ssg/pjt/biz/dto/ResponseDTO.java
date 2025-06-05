package com.ssg.pjt.biz.dto;

import lombok.Data;
import org.springframework.http.HttpStatus;

/**
 * packageName    : com.ssg.pjt.biz.dto
 * fileName       : ResponseDTO
 * author         : Daonlink
 * date           : 2025-06-05 오후 2:28
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-05        Daonlink       최초 생성
 */
@Data
public class ResponseDTO {

    private int httpStatus = HttpStatus.OK.value();
    private String code = "200";
    private String message = "Success";
    private Object data;

    public void res(int httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

    public void res(int httpStatus, String code, String message, Object data) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
        this.data = data;
    }
}

