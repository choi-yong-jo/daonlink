package com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res;

import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyListDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResCompanyDetailDTO {

    @Schema(description = "업체 상세 정보", example = "")
    private CompanyListDTO companyDetail;

}
