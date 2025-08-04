package com.ssg.pjt.biz.common.menu.impl;

import com.ssg.pjt.biz.common.menu.BizMenu;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.biz.common.menu.dto.SrchBizMenuDTO;
import com.ssg.pjt.biz.common.menu.mapper.BizMenuMapper;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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

@Slf4j
@Service
@RequiredArgsConstructor
public class BizMenuImpl implements BizMenu {

    private final BizMenuMapper cBizMenuMapper;

    /**
     * 메뉴 목록 조회
     * @date  2025-08-04
     * @param cSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizMenuDTO> findList(SrchBizMenuDTO cSrchBizMenuDTO) throws Exception {
        return cBizMenuMapper.findList( cSrchBizMenuDTO );
    }

    /**
     * 관리자 권한 메뉴 조회
     * @date  2025-08-04
     * @param pAdminAuthGrpUUID 권한그룹관리고유id
     * @param pAdminAuthUUID 관리자권한고유id
     * @param pMenuDept 메뉴DEPT
     * @return
     * @throws Exception
     */
    @Override
    public List<BizMenuDTO> findListByAuthMenuList(String pAdminAuthGrpUUID, String pAdminAuthUUID, int pMenuDept) throws Exception {

        SrchBizMenuDTO cSrchBizMenuDTO = SrchBizMenuDTO.builder()
                .adminAuthGrpUuid(pAdminAuthGrpUUID)
                .adminAuthUuid(pAdminAuthUUID)
                .menuDept(pMenuDept)
                .build();

        return cBizMenuMapper.findListByAuthMenuList(cSrchBizMenuDTO);
    }

    /**
     * 관리자 권한 메뉴 조회
     * 메뉴 고유 ID를 상위 메뉴 고유 ID 값으로 가지고 있는 하위 메뉴 목록 조회
     * 2Dept 이상 조회시 메뉴 고유ID 필수
     * @date  2025-08-04
     * @param pAdminAuthGrpUUID 권한그룹관리고유id
     * @param pAdminAuthUUID 관리자권한고유id
     * @param pMenuUUID 메뉴 고유ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizMenuDTO> findListByAuthMenuList(String pAdminAuthGrpUUID, String pAdminAuthUUID, String pMenuUUID) throws Exception {
        // 메뉴 고유ID 있는지 확인 여부
        if( StringUtils.isNull( pMenuUUID ) )
        {
            throw new ValidationCheckException(ResultCode.E9152, ResultCode.E9152_MSG);
        }

        SrchBizMenuDTO cSrchBizMenuDTO = SrchBizMenuDTO.builder()
                .adminAuthGrpUuid(pAdminAuthGrpUUID)
                .adminAuthUuid(pAdminAuthUUID)
                .menuUuid(pMenuUUID)
                .build();

        return cBizMenuMapper.findListByAuthMenuList(cSrchBizMenuDTO);
    }
}
