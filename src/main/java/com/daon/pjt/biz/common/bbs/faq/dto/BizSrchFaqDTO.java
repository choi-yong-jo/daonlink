package com.daon.pjt.biz.common.bbs.faq.dto;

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
@Schema(description = "FAQ 검색 DTO")
public class BizSrchFaqDTO extends SrchCommonDTO {

    private String faqUuid;       //FAQ고유ID
    private String faqCtgryCd;    //FAQ카테고리코드
    private String viewYn;        //노출여부
    private String srchSttDt;     //검색시작일자
    private String srchStpDt;     //검색종료일자
    private String question;      //질문
    private String crtrNm;        //생성자명
}
