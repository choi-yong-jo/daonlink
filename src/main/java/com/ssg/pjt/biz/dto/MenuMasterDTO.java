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
 * 설명:
 * - 메뉴 정보를 담는 DTO
 *
 * @author
 * @version
 */
@Data
public class MenuMasterDTO {
    private String menuUuid;          // 메뉴고유ID
    private String menuCode;          // 메뉴코드
    private String menuNm;            // 메뉴명
    private String menuDesc;          // 메뉴설명
    private String menuIconImgPath;   // 메뉴아이콘이미지경로
    private String menuUrl;           // 메뉴URL
    private String menuDept;         // 메뉴깊이
    private String upperMenuUuid;     // 상위메뉴고유ID
    private String upperMenuCd;       // 상위메뉴코드
    private Integer sortSeq;          // 정렬순서
    private String delYn;             // 삭제여부 (Y/N)
    private String viewYn;            // 노출여부 (Y/N)
    private String crtrUuid;          // 생성자 고유ID
    private LocalDateTime crtnDttm;   // 생성일시
    private String modrUuid;          // 수정자 고유ID
    private LocalDateTime modiDttm;   // 수정일시
}
