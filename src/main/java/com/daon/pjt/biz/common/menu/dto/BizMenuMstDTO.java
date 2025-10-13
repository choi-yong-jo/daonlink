package com.daon.pjt.biz.common.menu.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * BizMenuMstDTO.java
 * Menu DTO
 *
 * @author 김윤섭
 * @since 2025-08-12
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-12	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class BizMenuMstDTO extends CommonDTO implements Serializable {
    private String menuUuid;
    private String menuCd;
    private String menuNm;
    private String menuDesc;
    private String menuIconImgPath;
    private String menuUrl;
    private int menuDept;
    private String upperMenuUuid;
    private String upperMenuCd;
    private int sortSeq;
    private String delYn;
    private String viewYn;
    private String crtrUuid;
    private LocalDateTime crtnDttm;
    private String modrUuid;
    private LocalDateTime modiDttm;
}
