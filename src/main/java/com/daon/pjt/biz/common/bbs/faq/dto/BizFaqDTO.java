package com.daon.pjt.biz.common.bbs.faq.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "FAQ DTO")
public class BizFaqDTO extends CommonDTO {

    // 테이블 컬럼
    private String faqUuid;           //FAQ고유ID
    private String faqCtgryCd;        //FAQ카테고리코드
    private String viewYn;            //노출여부
    private String question;          //질문
    private String answer;            //답변
    private String delYn;             //삭제여부
    private String crtrUuid;          //생성자고유ID
    private LocalDateTime crtnDttm;   //생성일시
    private String modrUuid;          //변경자고유ID
    private LocalDateTime modiDttm;   //변경일시

    // 추가
    private String faqCtgryCdNm;      //FAQ카테고리코드명
    private String crtrNm;            //생성자명
    private String crtnDt;            //생성일자
    private String modrNm;            //변경자명
    private String modrDt;            //변경일자
}
