package com.ssg.pjt.platform.backoffice.api.common.menu.service;


import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;

import java.util.List;

/**
 * MenuController.java
 * Backoffice Menu 관리 관련 API Controller
 *
 * @author 김윤섭
 * @since 2025-08-04
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-04	김윤섭				최초 작성
 * </pre>
 */
public interface MenuService {

    /**
     * 관리자 권한에 따른 메뉴 목록 조회
     * @param adminUUID 관리자고유ID
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> getMenuList(String adminUUID) throws Exception;
}
