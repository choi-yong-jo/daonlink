package com.ssg.pjt.biz.common.menu;


import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.biz.common.menu.dto.SrchBizMenuDTO;

import java.util.List;

/**
 * BizMenu.java
 * Menu 관련 비즈니스 로직 처리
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
public interface BizMenu {

    /**
     * 메뉴 목록 조회
     * @date  2025-08-04
     * @param pSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> findList(SrchBizMenuDTO pSrchBizMenuDTO) throws Exception;

    /**
     * 관리자 권한 메뉴 조회
     * @date  2025-08-04
     * @param pAdminAuthGrpUUID 권한그룹관리고유id
     * @param pAdminAuthUUID 관리자권한고유id
     * @param pMenuDept 메뉴DEPT
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> findListByAuthMenuList(String pAdminAuthGrpUUID, String pAdminAuthUUID, int pMenuDept) throws Exception;

    /**
     * 관리자 권한 메뉴 조회
     * 메뉴 고유 ID를 상위 메뉴 고유 ID 값으로 가지고 있는 하위 메뉴 목록 조회
     * @date  2025-08-04
     * @param pAdminAuthGrpUUID 권한그룹관리고유id
     * @param pAdminAuthUUID 관리자권한고유id
     * @param pUpperMenuUUID 상위메뉴고유ID
     * @return
     * @throws Exception
     */
    List<BizMenuDTO> findListByAuthMenuList(String pAdminAuthGrpUUID, String pAdminAuthUUID, String pUpperMenuUUID) throws Exception;

}
