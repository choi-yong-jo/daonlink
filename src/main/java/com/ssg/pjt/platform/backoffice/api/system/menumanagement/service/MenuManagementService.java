package com.ssg.pjt.platform.backoffice.api.system.menumanagement.service;

import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface MenuManagementService {

    /**
     * 메뉴 트리구조 목록 조회
     * @param pReqMenuAllTreeDTO
     * @return
     * @throws Exception
     */
    ResMenuAllTreeDTO getMenuTreeList(ReqMenuAllTreeDTO pReqMenuAllTreeDTO) throws Exception;


    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 저장 처리
     * @param pRegistId
     * @param pReqSaveMenuDTO
     * @return
     * @throws Exception
     */
    int saveMenu(String pRegistId, ReqSaveMenuDTO pReqSaveMenuDTO) throws Exception;

    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 삭제 처리
     * @param pRegistId
     * @param pReqRemoveMenuDTO
     * @return
     * @throws Exception
     */
    int removeMenu(String pRegistId, ReqRemoveMenuDTO pReqRemoveMenuDTO) throws Exception;
}
