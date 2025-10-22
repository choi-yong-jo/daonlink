package com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req;

import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeSaveDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqFeeSaveDTO implements Serializable {
    private List<FeeSaveDTO> feeSaveList;
}
