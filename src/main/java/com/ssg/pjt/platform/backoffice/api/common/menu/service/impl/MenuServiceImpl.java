package com.ssg.pjt.platform.backoffice.api.common.menu.service.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.menu.BizMenu;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.common.menu.service.MenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final BizAdmin cBizAdmin;
    private final BizMenu cBizMenu;

    /**
     * 관리자 권한에 따른 메뉴 목록 조회
     * @param adminUUID 관리자고유ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizMenuDTO> getMenuList(String adminUUID) throws Exception {
        
        // 관리자 정보 조회
        BizAdminDTO cBizAdminDTO = cBizAdmin.findOneByAdminMstUUID(adminUUID);

        if( cBizAdminDTO == null ){
            throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);
        }
        
        // 관리자 권한 정보 조회
        String sAdminAuthGrpUuid = cBizAdminDTO.getAdminAuthGrpUuid();
        String sAdminAuthUuid = cBizAdminDTO.getAdminAuthUuid();

        if(StringUtils.isNull( sAdminAuthGrpUuid )) {
            throw new ValidationCheckException(ResultCode.E9151, ResultCode.E9151_MSG);
        }

        if(StringUtils.isNull( sAdminAuthUuid )) {
            throw new ValidationCheckException(ResultCode.E9151, ResultCode.E9151_MSG);
        }

        List<BizMenuDTO> rsMenuList = cBizMenu.findListByAuthMenuList(sAdminAuthGrpUuid, sAdminAuthUuid, 1);

        for( BizMenuDTO rsMenu : rsMenuList ) {
            // 메뉴고유ID
            String sMenuUUID = rsMenu.getMenuUuid();
            // 메뉴 고유 ID를 상위 메뉴 고유 ID 값으로 가지고 있는 하위 메뉴 목록 조회
            List<BizMenuDTO> rsSubMenuList = cBizMenu.findListByAuthMenuList(sAdminAuthGrpUuid, sAdminAuthUuid, sMenuUUID);
            rsMenu.setSubMenuList( rsSubMenuList );
        }


        return rsMenuList;
    }
}
