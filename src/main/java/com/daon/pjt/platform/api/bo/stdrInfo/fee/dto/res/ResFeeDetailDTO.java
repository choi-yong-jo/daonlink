package com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res;

import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeDetailDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResFeeDetailDTO {

    @Schema(description = "수수료 상세 정보", example = "")
    private FeeDetailDTO feeDetail;

}
