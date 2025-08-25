package com.ssg.pjt.platform.backoffice.api.system.menumanagement.service;

import com.ssg.pjt.core.config.api.dto.ResponseDto;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.req.ReqMenuAllTreeDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.req.ReqRemoveMenuDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.req.ReqSaveMenuDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.res.ResMenuAllTreeDTO;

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
    ResponseDto saveMenu(String pRegistId, ReqSaveMenuDTO pReqSaveMenuDTO) throws Exception;

    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 삭제 처리
     * @param pRegistId
     * @param pReqRemoveMenuDTO
     * @return
     * @throws Exception
     */
    ResponseDto removeMenu(String pRegistId, ReqRemoveMenuDTO pReqRemoveMenuDTO) throws Exception;
}
