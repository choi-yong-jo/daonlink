package com.daon.pjt.biz.common.bbs.qna.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "QNA DTO")
public class BizQnaDTO extends CommonDTO {

    // 테이블 컬럼
    private String qnaUuid;           //QNA고유ID
    private String qnaCtgryCd;        //QNA카테고리코드
    private String viewYn;            //노출여부
    private String title;             //제목
    private String question;          //질문
    private String questionCrtrUuid;  //질문작성자고유ID
    private String questionCrtnDttm;  //질문작성일시
    private String answer;            //답변
    private String answerCrtrUuid;    //답변작성자고유ID
    private String answerCrtnDttm;    //답변작성일시
    private String delYn;             //삭제여부
    private String crtrUuid;          //생성자고유ID
    private LocalDateTime crtnDttm;   //생성일시
    private String modrUuid;          //변경자고유ID
    private LocalDateTime modiDttm;   //변경일시

    // 추가
    private String questionCrtrNm;    //질문작성자명
    private String questionCrtnDt;    //질문작성일자
    private String answerCrtrNm;      //답변작성자명
    private String answerCrtnDt;      //답변작성일자
    private String crtrNm;            //생성자명
    private String crtnDt;            //생성일자
    private String modrNm;            //변경자명
    private String modrDt;            //변경일자
}
