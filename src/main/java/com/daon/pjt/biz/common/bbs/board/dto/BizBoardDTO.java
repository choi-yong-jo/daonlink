package com.daon.pjt.biz.common.bbs.board.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;


@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Schema(description = "게시판 DTO")
public class BizBoardDTO extends CommonDTO {

    // 테이블 컬럼
    private String boardUuid;           //게시판고유ID
    private String boardCtgryCd;        //게시판카테고리코드
    private String boardStatTypCd;      //게시물상태분류구분코드
    private String viewYn;              //노출여부
    private String viewSttDt;           //노출시작일자
    private String viewSttTm;           //노출시작시간
    private String viewStpDt;           //노출종료일자
    private String viewStpTm;           //노출종료시간
    private String title;               //제목
    private String cntnt;               //내용
    private String atchmflCnncUuid;     //첨부파일연결고유ID //TODO 첨부파일 컴포넌트 개발 완료 후 필요 파라미터 세팅 수정
    private String combineUuid;         //첨부파일연결고유ID //TODO 첨부파일 컴포넌트 개발 완료 후 필요 파라미터 세팅 수정
    private String delYn;               //삭제여부
    private String crtrUuid;            //생성자고유ID
    private LocalDateTime crtnDttm;     //생성일시
    private String modrUuid;            //변경자고유ID
    private LocalDateTime modiDttm;     //변경일시

    // 추가
    private String boardCtgryCdNm;      //게시판카테고리코드명
    private String boardStatTypCdNm;    //게시물상태구분코드명
    private String crtrNm;              //생성자명
    private String crtnDt;              //생성일자
    private String modrNm;              //변경자명
}
