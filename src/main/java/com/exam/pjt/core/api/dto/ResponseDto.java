package com.exam.pjt.core.api.dto;

import lombok.*;
import org.springframework.http.ResponseEntity;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResponseDto {

    private Object data;

}
