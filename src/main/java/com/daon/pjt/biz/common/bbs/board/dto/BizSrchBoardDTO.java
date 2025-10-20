package com.daon.pjt.biz.common.bbs.board.dto;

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
public class BizSrchBoardDTO extends SrchCommonDTO {

    private String boardUuid;       //게시판고유ID
    private String boardCtgryCd;    //게시판 카테고리 코드
    private String boardStatTypCd;  //게시물상태분류구분코드(0000:일반 9999:긴급)
    private String viewYn;          //노출여부
    private String srchSttDt;       //검색시작일자
    private String srchStpDt;       //검색종료일자
    private String title;           //제목
    private String crtrNm;          //등록자명
}
