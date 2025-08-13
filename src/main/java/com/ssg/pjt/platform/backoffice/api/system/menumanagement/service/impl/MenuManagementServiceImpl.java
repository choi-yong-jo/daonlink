package com.ssg.pjt.platform.backoffice.api.system.menumanagement.service.impl;

import com.ssg.pjt.biz.common.menu.BizMenu;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.biz.common.menu.dto.BizMenuMstDTO;
import com.ssg.pjt.biz.common.menu.dto.SrchBizMenuDTO;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.ReqMenuAllTreeDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.ReqRemoveMenuDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.ReqSaveMenuDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.dto.ResMenuAllTreeDTO;
import com.ssg.pjt.platform.backoffice.api.system.menumanagement.service.MenuManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuManagementServiceImpl implements MenuManagementService {

    private final BizMenu cBizMenu;

    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 트리구조 목록 조회
     * @param pReqMenuAllTreeDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResMenuAllTreeDTO getMenuTreeList(ReqMenuAllTreeDTO pReqMenuAllTreeDTO) throws Exception {

        SrchBizMenuDTO cSrchBizMenuDTO = SrchBizMenuDTO.builder()
                .build();
        List<BizMenuDTO> rsMenuTreeList = cBizMenu.findList( cSrchBizMenuDTO );

        return ResMenuAllTreeDTO.builder()
                .menuTreeList( rsMenuTreeList )
                .build();
    }

    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 저장 처리
     * @param pRegistId
     * @param pReqSaveMenuDTO
     * @return
     * @throws Exception
     */
    @Override
    public int saveMenu(String pRegistId, ReqSaveMenuDTO pReqSaveMenuDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "saveMenu");

        LogUtils.info( sOperation, "pReqSaveMenuDTO", pReqSaveMenuDTO);

        BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                .menuUuid(pReqSaveMenuDTO.getMenuUuid())
                .menuCd(pReqSaveMenuDTO.getMenuCode())
                .menuNm(pReqSaveMenuDTO.getMenuNm())
                .menuDesc(pReqSaveMenuDTO.getMenuDesc())
                .menuIconImgPath(pReqSaveMenuDTO.getMenuIconImgPath())
                .menuUrl(pReqSaveMenuDTO.getMenuUrl())
                .menuDept(pReqSaveMenuDTO.getMenuDept())
                .upperMenuUuid(pReqSaveMenuDTO.getMenuUuid())
                .upperMenuCd(pReqSaveMenuDTO.getMenuCode())
                .sortSeq(pReqSaveMenuDTO.getSortSeq())
                .viewYn(pReqSaveMenuDTO.getViewYn())
                .build();

        cBizMenu.executeSaveMenu(pRegistId, cBizMenuMstDTO);

        return 0;
    }

    @Override
    public int removeMenu(String pRegistId, ReqRemoveMenuDTO pReqRemoveMenuDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeMenu");

        LogUtils.info( sOperation, "pReqRemoveMenuDTO", pReqRemoveMenuDTO);

        BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                .menuUuid(pReqRemoveMenuDTO.getMenuUuid())
                .build();

        cBizMenu.executeRemoveMenu(pRegistId, cBizMenuMstDTO);

        return 0;
    }
}
