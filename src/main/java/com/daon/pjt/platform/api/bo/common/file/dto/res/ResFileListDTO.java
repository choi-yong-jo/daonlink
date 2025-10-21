package com.daon.pjt.platform.api.bo.common.file.dto.res;


import com.daon.pjt.platform.api.bo.common.file.dto.FileDetailDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.List;

/**
 * ResFileListDTO.java
 * 첨부파일 조회 요청 응답 DTO
 *
 * @author 황인휘
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-21	황인휘				최초 작성
 * </pre>
 * @since 2025-10-21
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResFileListDTO {

    private List<FileDetailDTO> fileList;

}