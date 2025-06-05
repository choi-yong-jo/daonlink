package com.ssg.pjt.biz.dto;

import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
/**
 * Class: MenuMasterDTO
 * <p>
 * 설명:
 *
 * @author Daonlink
 * @version 2025-05-29
 */
@Data
public class MenuMasterDTO {
    private String menuCd;        // 메뉴코드
    private String workScope;     // 업무구분
    private String menuNm;        // 메뉴명
    private String pageNm;        // 페이지명
    private String pageCd;        // 페이지 코드
    private String menuUrl;       // 메뉴URL
    private String menuDept;      // 메뉴깊이
    private String menuDesc;      // 메뉴설명
    private String upperMenuCd;   // 상위 메뉴 코드
    private String viewYn;        // 노출여부
    private Integer sortNo;       // 정렬순서
    private String useYn;         // 사용여부
    private String instId;        // 등록자
    private LocalDateTime instDttm; // 등록일시
    private String updtId;        // 수정자
    private LocalDateTime updtDttm; // 수정일시

}
