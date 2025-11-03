package com.daon.pjt.biz.common.file.dto;

import com.daon.pjt.core.extend.dto.SrchCommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "게시판 검색 DTO")
public class BizSrchFileDTO extends SrchCommonDTO {

    private String atchmflCnncUuid; //첨부파일연결고유ID
    private String fileUuid;        //파일고유ID

}
