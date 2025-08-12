package com.ssg.pjt.biz.common.menu.impl;

import com.ssg.pjt.biz.common.menu.BizMenu;
import com.ssg.pjt.biz.common.menu.dto.BizMenuDTO;
import com.ssg.pjt.biz.common.menu.dto.BizMenuMstDTO;
import com.ssg.pjt.biz.common.menu.dto.SrchBizMenuDTO;
import com.ssg.pjt.biz.common.menu.mapper.BizMenuMapper;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.core.utils.logs.LogUtils;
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
     * 메뉴 정보 조회
     * @date  2025-08-04
     * @param pSrchBizMenuDTO
     * @return
     * @throws Exception
     */
    @Override
    public BizMenuMstDTO findOne( SrchBizMenuDTO pSrchBizMenuDTO) throws Exception {
        return cBizMenuMapper.findOne(pSrchBizMenuDTO);
    }

    /**
     * 메뉴 정보 조회
     * @date  2025-08-12
     * @param pMenuUuid
     * @return
     * @throws Exception
     */
    @Override
    public BizMenuMstDTO findOneByMenuUuid( String pMenuUuid) throws Exception {
        SrchBizMenuDTO cSrchBizMenuDTO = SrchBizMenuDTO.builder()
                .srchMenuUuid(pMenuUuid)
                .build();

        return this.findOne(cSrchBizMenuDTO);
    }

    /**
     * 하위 메뉴 정보 조회
     * @date  2025-08-12
     * @param pUpperMenuUuid
     * @return
     * @throws Exception
     */
    @Override
    public BizMenuMstDTO findOneByLowerMenuUuid(String pUpperMenuUuid) throws Exception {
        SrchBizMenuDTO cSrchBizMenuDTO = SrchBizMenuDTO.builder()
                .srchUpperMenuUuid(pUpperMenuUuid)
                .build();

        return this.findOne(cSrchBizMenuDTO);
    }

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

    @Override
    public boolean removeOne(String pRegistId, BizMenuMstDTO pBizMenuMstDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeOne");

        LogUtils.info( sOperation, "pBizMenuMstDTO", pBizMenuMstDTO);
        try {
            pBizMenuMstDTO.setRegistId( pRegistId );
            cBizMenuMapper.removeOne(pBizMenuMstDTO);
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean removeOneByMenuUuid(String pRegistId, String pMenuUuid) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeOneByMenuUuid");

        try {

            BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                    .menuUuid(pMenuUuid)
                    .build();

            this.removeOne( pRegistId, cBizMenuMstDTO );
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean removeOneByUpperMenuUuid(String pRegistId, String pUpperMenuId) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "removeOneByUpperMenuUuid");

        try {

            BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                    .upperMenuUuid(pUpperMenuId)
                    .build();

            this.removeOne( pRegistId, cBizMenuMstDTO );
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean deleteOne(String pRegistId, BizMenuMstDTO pBizMenuMstDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "deleteOne");
        LogUtils.info( sOperation, "pBizMenuMstDTO", pBizMenuMstDTO);
        try {
            pBizMenuMstDTO.setRegistId( pRegistId );
            cBizMenuMapper.deleteOne(pBizMenuMstDTO);
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean deleteOneByMenuUuid(String pRegistId, String pMenuUuid) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "deleteOneByMenuUuid");
        LogUtils.info( sOperation, "pMenuUuid", pMenuUuid);

        try {

            BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                    .menuUuid(pMenuUuid)
                    .build();

            this.deleteOne( pRegistId, cBizMenuMstDTO );
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean deleteOneByUpperMenuUuid(String pRegistId, String pUpperMenuUuid) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "deleteOneByUpperMenuUuid");
        LogUtils.info( sOperation, "pUpperMenuUuid", pUpperMenuUuid);

        try {

            BizMenuMstDTO cBizMenuMstDTO = BizMenuMstDTO.builder()
                    .upperMenuUuid(pUpperMenuUuid)
                    .build();

            this.deleteOne( pRegistId, cBizMenuMstDTO );
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean executeSaveMenu(String pRegistId, BizMenuMstDTO pBizMenuMstDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "executeSaveMenu");
        LogUtils.info( sOperation, "pBizMenuMstDTO", pBizMenuMstDTO);

        try {

            String sMenuUuid = pBizMenuMstDTO.getMenuUuid();
            if( StringUtils.isNull(sMenuUuid) ){
                pBizMenuMstDTO.setRegistId( pRegistId );
                cBizMenuMapper.insertMenuMst(pBizMenuMstDTO);
            }
            else
            {
                pBizMenuMstDTO.setRegistId( pRegistId );
                cBizMenuMapper.updateMenuMst(pBizMenuMstDTO);
            }

        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
    }

    @Override
    public boolean executeRemoveMenu(String pRegistId, BizMenuMstDTO pBizMenuMstDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "executeRemoveMenu");

        LogUtils.info( sOperation, "pBizMenuMstDTO", pBizMenuMstDTO);
        try {
            String sMenuUuid = pBizMenuMstDTO.getMenuUuid();
            /**
             * 현재 메뉴 정보 등록 확인
             */
            BizMenuMstDTO rsBizMenuMstDTO = this.findOneByMenuUuid( sMenuUuid );
            /**
             * 없을 경우 Error 응답 발생
             */
            if( rsBizMenuMstDTO == null ){
                throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);
            }

            /**
             * 선택된 메뉴의 하위 메뉴 있을 경우 하위 메뉴 전체 삭제 처리
             */
            BizMenuMstDTO rsLowerMenu = this.findOneByLowerMenuUuid( sMenuUuid );
            if( rsLowerMenu != null ){
                this.deleteOneByUpperMenuUuid( sMenuUuid, rsLowerMenu.getUpperMenuUuid() );
            }

            /**
             * 선택된 메뉴 삭제 처리
             */
            this.deleteOneByMenuUuid( sMenuUuid, sMenuUuid );

        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            return false;
        }

        return true;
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
                .srchAdminAuthGrpUuid(pAdminAuthGrpUUID)
                .srchAdminAuthUuid(pAdminAuthUUID)
                .srchMenuDept(pMenuDept)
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
                .srchAdminAuthGrpUuid(pAdminAuthGrpUUID)
                .srchAdminAuthUuid(pAdminAuthUUID)
                .srchMenuUuid(pMenuUUID)
                .build();

        return cBizMenuMapper.findListByAuthMenuList(cSrchBizMenuDTO);
    }
}
