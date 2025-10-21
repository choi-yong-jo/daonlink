package com.daon.pjt.platform.api.bo.system.menumanagement.service.impl;

import com.daon.pjt.biz.common.menu.BizMenu;
import com.daon.pjt.biz.common.menu.dto.BizMenuDTO;
import com.daon.pjt.biz.common.menu.dto.BizMenuMstDTO;
import com.daon.pjt.biz.common.menu.dto.SrchBizMenuDTO;
import com.daon.pjt.core.config.api.dto.ResponseDto;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.MenuDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqMenuAllTreeDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqRemoveMenuDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.req.ReqSaveMenuDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.dto.res.ResMenuAllTreeDTO;
import com.daon.pjt.platform.api.bo.system.menumanagement.service.MenuManagementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

        List<MenuDTO> alMenuTreeList = new ArrayList<>();
        for( BizMenuDTO rsDTO : rsMenuTreeList ){
            MenuDTO cMenuDTO = MenuDTO.builder()
                    .menuUuid( rsDTO.getMenuUuid() )
                    .menuCd( rsDTO.getMenuCd() )
                    .menuNm( rsDTO.getMenuNm() )
                    .menuIconImgPath( rsDTO.getMenuIconImgPath() )
                    .menuDept( rsDTO.getMenuDept() )
                    .upperMenuUuid(rsDTO.getUpperMenuUuid() )
                    .upperMenuCd( rsDTO.getMenuUuid() )
                    .menuUrl( rsDTO.getMenuUrl() )
                    .viewYn( rsDTO.getViewYn() )
                    .srchYn( rsDTO.getSrchYn() )
                    .saveYn( rsDTO.getSaveYn() )
                    .apprYn( rsDTO.getApprYn() )
                    .printYn( rsDTO.getPrintYn() )
                    .sortSeq( rsDTO.getSortSeq() )
                    .build();

            alMenuTreeList.add(cMenuDTO);
        }

        return ResMenuAllTreeDTO.builder()
                .menuTreeList( alMenuTreeList )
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
    public ResponseDto saveMenu(String pRegistId, ReqSaveMenuDTO pReqSaveMenuDTO) throws Exception {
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
                .upperMenuUuid(pReqSaveMenuDTO.getUpperMenuUuid())
                .upperMenuCd(pReqSaveMenuDTO.getMenuCode())
                .sortSeq(pReqSaveMenuDTO.getSortSeq())
                .viewYn(pReqSaveMenuDTO.getViewYn())
                .build();

        cBizMenu.executeSaveMenu(pRegistId, cBizMenuMstDTO);

        return ResponseDto.builder().build();
    }

    /**
     * 시스템관리 > 메뉴관리
     * 메뉴 삭제 처리
     * @param pRegistId
     * @param pReqRemoveMenuDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResponseDto removeMenu(String pRegistId, ReqRemoveMenuDTO pReqRemoveMenuDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeMenu");

        LogUtils.info( sOperation, "pReqRemoveMenuDTO", pReqRemoveMenuDTO);

        BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                .menuUuid(pReqRemoveMenuDTO.getMenuUuid())
                .build();

        cBizMenu.executeRemoveMenu(pRegistId, cBizMenuMstDTO);

        return ResponseDto.builder().build();
    }
}
