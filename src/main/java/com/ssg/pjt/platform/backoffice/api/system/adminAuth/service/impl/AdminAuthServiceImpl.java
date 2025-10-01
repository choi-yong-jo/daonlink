package com.ssg.pjt.platform.backoffice.api.system.adminAuth.service.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.BizAdminAuthGrp;
import com.ssg.pjt.biz.common.admin.dto.*;
import com.ssg.pjt.biz.common.menu.BizMenu;
import com.ssg.pjt.core.constant.InitStatus;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthAdminListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.req.ReqAdminAuthMenuMappingListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.service.AdminAuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminAuthServiceImpl implements AdminAuthService {

    private final BizAdminAuthGrp cBizAdminAuthGrp;

    private final BizAdmin cBizAdmin;

    /**
     * 시스템 관리 > 관리자 관리
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 목록 조회
     * @date 2025-08-19
     * @param reqAdminAuthGrpListDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthGrpListDTO getAdminAuthGrpList(ReqAdminAuthGrpListDTO reqAdminAuthGrpListDTO) throws Exception {

        SrchBizAdminDTO cSrchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpNm( reqAdminAuthGrpListDTO.getSrchAdminAuthGrpNm() )
                .build();

        List<BizAdminAuthGrpDTO> rsAdminAuthGrpList = cBizAdminAuthGrp.findAdminAuthGroupList(cSrchBizAdminDTO);
        List<AdminAuthGrpDTO> alAdminAuthGrpList = new ArrayList<>();

        for( BizAdminAuthGrpDTO rsDTO : rsAdminAuthGrpList){
            AdminAuthGrpDTO cAdminAuthGrpDTO = AdminAuthGrpDTO.builder()
                    .adminAuthGrpUuid(rsDTO.getAdminAuthGrpUuid())
                    .adminAuthGrpNm(rsDTO.getAdminAuthGrpNm())
                    .adminAuthGrpDesc(rsDTO.getAdminAuthGrpDesc())
                    .adminAuthUseCnt(rsDTO.getAdminAuthUseCnt())
                    .build();
            alAdminAuthGrpList.add( cAdminAuthGrpDTO );
        }

        return ResAdminAuthGrpListDTO.builder()
                .adminAuthGrpList(alAdminAuthGrpList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 상세 목록 조회
     * @date 2025-08-19
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(ReqAdminAuthGrpDtlListDTO pReqAdminAuthGrpDtlListDTO) throws Exception {

        List<BizAdminAuthGrpDtlDTO> rsAdminAuthGrpDtlList = cBizAdminAuthGrp.findAdminAuthGroupDetailList( pReqAdminAuthGrpDtlListDTO.getSrchAdminAuthGrpUuid() );

        List<AdminAuthGrpDtlDTO> alAdminAuthGrpDtlList = new ArrayList<>();

        for( BizAdminAuthGrpDtlDTO rsDTO : rsAdminAuthGrpDtlList){
            AdminAuthGrpDtlDTO cAdminAuthGrpDtlDTO = AdminAuthGrpDtlDTO.builder()
                    .adminAuthUuid(rsDTO.getAdminAuthUuid())
                    .adminAuthGrpUuid(rsDTO.getAdminAuthGrpUuid())
                    .adminAuthNm(rsDTO.getAdminAuthNm())
                    .adminAuthDesc(rsDTO.getAdminAuthDesc())
                    .authUserCnt(rsDTO.getAdminAuthUseCnt())
                    .build();
            alAdminAuthGrpDtlList.add( cAdminAuthGrpDtlDTO );
        }

        return ResAdminAuthGrpDtlListDTO.builder()
                .adminAuthGrpDtlList(alAdminAuthGrpDtlList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 권한 관리 > 권한 메뉴 목록 조회
     * 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthMenuMappingListDTO getAuthMenuMappingList(ReqAdminAuthMenuMappingListDTO pReqAdminAuthMenuMappingListDTO) throws Exception {

        String sAdminAuthGrpUuid = pReqAdminAuthMenuMappingListDTO.getSrchAdminAuthGrpUuid();
        String sAdminAuthUuid = pReqAdminAuthMenuMappingListDTO.getSrchAdminAuthUuid();

         List<BizAdminAuthMenuMappingDTO> rsBizAdminAuthMenuMappingList = cBizAdminAuthGrp.findAdminAuthMenuMappingList( sAdminAuthGrpUuid, sAdminAuthUuid , 1);

        List<AdminAuthMenuMappingListDTO>  alAdminAuthMenuMappingList = new ArrayList<>();
        for(BizAdminAuthMenuMappingDTO rsDTO : rsBizAdminAuthMenuMappingList){
            alAdminAuthMenuMappingList.add( this.makeAdminAuthMenuData(rsDTO));


            List<BizAdminAuthMenuMappingDTO> rsBizAdminAuthSubMenuMappingList = cBizAdminAuthGrp.findAdminAuthMenuMappingList( sAdminAuthGrpUuid, sAdminAuthUuid , rsDTO.getMenuUuid());

            for(BizAdminAuthMenuMappingDTO rsSubDTO : rsBizAdminAuthSubMenuMappingList){
                alAdminAuthMenuMappingList.add(this.makeAdminAuthMenuData(rsSubDTO));
            }

        }

        return ResAdminAuthMenuMappingListDTO.builder()
                .adminAuthMenuMappingList(alAdminAuthMenuMappingList)
                .build();
    }

    /**
     * [공통] 관리자 권한 메뉴 상위, 하위 메뉴 데이터 매핑 생성
     * @param rsDTO
     * @return
     */
    private AdminAuthMenuMappingListDTO makeAdminAuthMenuData(BizAdminAuthMenuMappingDTO rsDTO){
        AdminAuthMenuMappingListDTO cAdminAuthMenuMappingListDTO = AdminAuthMenuMappingListDTO.builder()
                .adminAuthMenuMppUuid(rsDTO.getAdminAuthMenuMppUuid())
                .adminAuthUuid(rsDTO.getAdminAuthUuid())
                .menuUuid(rsDTO.getMenuUuid())
                .menuNm(rsDTO.getMenuNm())
                .menuDept( rsDTO.getMenuDept() )
                .upperMenuUuid( rsDTO.getUpperMenuUuid() )
                .viewYn(rsDTO.getViewYn())
                .srchYn(rsDTO.getSrchYn())
                .saveYn(rsDTO.getSaveYn())
                .reqYn(rsDTO.getReqYn())
                .apprYn(rsDTO.getApprYn())
                .printYn(rsDTO.getPrintYn())
                .isLeaf(true)
                .expanded(true)
                .loaded(true)
                .build();
        return cAdminAuthMenuMappingListDTO;
    }


    /**
     * 시스템 관리 > 관리자 권한 관리 > 관리자 목록 조회
     * 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthAdminListDTO getAdminAuthAdminList(ReqAdminAuthAdminListDTO pReqAdminAuthAdminListDTO) throws Exception {

        SrchBizAdminDTO cSrchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpUuid(pReqAdminAuthAdminListDTO.getSrchAdminAuthGrpUuid() )
                .srchAdminAuthUuid( pReqAdminAuthAdminListDTO.getSrchAdminAuthUuid() )
                .srchAdminNm(pReqAdminAuthAdminListDTO.getSrchAdminNm() )
                .build();

        List<BizAdminDTO> rsAdminList = cBizAdmin.findList( cSrchBizAdminDTO );
        List<AdminAuthAdminDTO> alAdminAuthAdminList = new ArrayList<>();
        for( BizAdminDTO rsDTO : rsAdminList){
            AdminAuthAdminDTO cAdminAuthAdminDTO = AdminAuthAdminDTO.builder()
                    .adminUuid(rsDTO.getAdminUuid())
                    .adminLoginId(rsDTO.getAdminLoginId())
                    .adminNm(rsDTO.getAdminNm())
                    .build();
            alAdminAuthAdminList.add(cAdminAuthAdminDTO);
        }

        return ResAdminAuthAdminListDTO.builder()
                .adminAuthAdminList(alAdminAuthAdminList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @param pRegistId
     * @param pReqSaveAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResSaveAdminAuthGrpDTO saveAdminAuthGrp(String pRegistId, ReqSaveAdminAuthGrpDTO pReqSaveAdminAuthGrpDTO) throws Exception {

        List<AdminAuthGrpSaveDTO> rsAdminAuthGrpList = new ArrayList<>();
        for( AdminAuthGrpSaveDTO pDTO : pReqSaveAdminAuthGrpDTO.getAdminAuthGrpList()){

            String sRowStatus = pDTO.getRowStatus();
            // 등록인 경우 AdminAuthGrpUuid값 초기화
            // Grid에서 임의의 값 전송 처리 됨
            if( sRowStatus.equals(InitStatus.INSERT) )
                pDTO.setAdminAuthGrpUuid("");

            BizAdminAuthGrpDTO cBizAdminAuthGrpDTO = BizAdminAuthGrpDTO.builder()
                    .adminAuthGrpUuid(pDTO.getAdminAuthGrpUuid())
                    .adminAuthGrpNm(pDTO.getAdminAuthGrpNm())
                    .adminAuthGrpDesc(pDTO.getAdminAuthGrpDesc())
                    .build();

            BizAdminAuthGrpDTO rsBizAdminAuthGrpDTO = cBizAdminAuthGrp.executeSaveAdminAuthGrp(pRegistId, cBizAdminAuthGrpDTO);

            AdminAuthGrpSaveDTO cAdminAuthGrpSaveDTO = AdminAuthGrpSaveDTO.builder()
                    .adminAuthGrpUuid(rsBizAdminAuthGrpDTO.getAdminAuthGrpUuid())
                    .build();

            rsAdminAuthGrpList.add(cAdminAuthGrpSaveDTO);
        }

        return ResSaveAdminAuthGrpDTO.builder()
                .adminAuthGrpList( rsAdminAuthGrpList )
                .build();
    }

    @Override
    public ResSaveAdminAuthGrpDtlDTO saveAdminAuthGrpDtl(String pRegistId, ReqSaveAdminAuthGrpDtlDTO pReqSaveAdminAuthGrpDtlDTO) throws Exception {
        String sOperation = LogUtils.getOperation(this.getClass(), "saveAdminAuthGrpDtl");

        LogUtils.info(sOperation, "ReqSaveAdminAuthGrpDtlDTO", pReqSaveAdminAuthGrpDtlDTO);

        List<AdminAuthGrpDtlSaveDTO> rsAdminAuthGrpDtlList = new ArrayList<>();
        for( AdminAuthGrpDtlSaveDTO pDTO : pReqSaveAdminAuthGrpDtlDTO.getAdminAuthDtlList()  ){

            String sRowStatus = pDTO.getRowStatus();
            // 등록인 경우 AdminAuthGrpUuid값 초기화
            // Grid에서 임의의 값 전송 처리 됨
            if( sRowStatus.equals(InitStatus.INSERT) )
                pDTO.setAdminAuthUuid("");

            BizAdminAuthGrpDtlDTO cBizAdminAuthGrpDTO = BizAdminAuthGrpDtlDTO.builder()
                    .adminAuthGrpUuid(pDTO.getAdminAuthGrpUuid())
                    .adminAuthUuid(pDTO.getAdminAuthUuid())
                    .adminAuthNm(pDTO.getAdminAuthNm())
                    .adminAuthDesc(pDTO.getAdminAuthDesc())
                    .build();

            BizAdminAuthGrpDtlDTO rsBizAdminAuthGrpDtlDTO = cBizAdminAuthGrp.executeSaveAdminAuthGrpDtl(pRegistId, cBizAdminAuthGrpDTO);

            AdminAuthGrpDtlSaveDTO cAdminAuthGrpSaveDTO = AdminAuthGrpDtlSaveDTO.builder()
                    .adminAuthGrpUuid(rsBizAdminAuthGrpDtlDTO.getAdminAuthGrpUuid())
                    .adminAuthUuid(rsBizAdminAuthGrpDtlDTO.getAdminAuthUuid())
                    .build();

            rsAdminAuthGrpDtlList.add(cAdminAuthGrpSaveDTO);
        }

        return ResSaveAdminAuthGrpDtlDTO.builder()
                .adminAuthGrpUuid( pReqSaveAdminAuthGrpDtlDTO.getAdminAuthGrpUuid() )
                .adminAuthGrpDtlList(rsAdminAuthGrpDtlList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 메뉴 매핑 저장 처리
     * @param pRegistId
     * @param pReqSaveAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthMenuMappingSaveDTO saveAdminAuthMenuMapping(String pRegistId, ReqSaveAuthMenuMappingDTO pReqSaveAuthMenuMappingDTO) throws Exception {

        String sAdminAuthGrpUuid = pReqSaveAuthMenuMappingDTO.getAdminAuthGrpUuid();
        String sAdminAuthUuid = pReqSaveAuthMenuMappingDTO.getAdminAuthUuid();


        List<AdminAuthMenuMappingSaveDTO> alAdminAuthMenuMappingSaveDTOList = new ArrayList<>();

        for( AdminAuthMenuMappingSaveDTO pDTO :  pReqSaveAuthMenuMappingDTO.getAuthMenuMappingList() )
        {

            BizAdminAuthMenuMappingDTO cBizAdminAuthMenuMappingDTO = BizAdminAuthMenuMappingDTO.builder()
                    .adminAuthMenuMppUuid(pDTO.getAdminAuthMenuMppUuid())
                    .adminAuthUuid( sAdminAuthUuid )
                    .menuUuid(pDTO.getMenuUuid())
                    .viewYn( pDTO.getViewYn() )
                    .srchYn( pDTO.getSrchYn() )
                    .saveYn( pDTO.getSaveYn() )
                    .reqYn( pDTO.getReqYn() )
                    .apprYn( pDTO.getApprYn() )
                    .printYn( pDTO.getPrintYn() )
                    .build();

            BizAdminAuthMenuMappingDTO rsBizAdminAuthMenuMappingDTO = cBizAdminAuthGrp.executeSaveAdminAuthMenuMapping(pRegistId, cBizAdminAuthMenuMappingDTO);

            AdminAuthMenuMappingSaveDTO cAdminAuthMenuMappingSaveDTO = AdminAuthMenuMappingSaveDTO.builder()
                    .adminAuthMenuMppUuid( rsBizAdminAuthMenuMappingDTO.getAdminAuthMenuMppUuid() )
                    .build();

            alAdminAuthMenuMappingSaveDTOList.add(cAdminAuthMenuMappingSaveDTO);
        }

        return ResAdminAuthMenuMappingSaveDTO.builder()
                .adminAuthGrpUuid( sAdminAuthGrpUuid )
                .adminAuthUuid( sAdminAuthUuid )
                .authMenuMappingList(alAdminAuthMenuMappingSaveDTOList)
                .build();
    }


    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 삭제 처리
     * @param pRegistId
     * @param pReqRemoveAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResRemoveAdminAuthGrpDTO removeAdminAuthGrpMst(String pRegistId, ReqRemoveAdminAuthGrpDTO pReqRemoveAdminAuthGrpDTO) throws Exception {

        for( String pAdminAuthGrpUuid : pReqRemoveAdminAuthGrpDTO.getAdminAuthGrpList())
        {
            BizAdminAuthGrpDTO cBizAdminAuthGrpDTO = BizAdminAuthGrpDTO.builder()
                    .adminAuthGrpUuid( pAdminAuthGrpUuid )
                    .build();

            // 관리자 권한 상세 목록 조회
            List<BizAdminAuthGrpDtlDTO> rsAdminAuthGroupDetailList = cBizAdminAuthGrp.findAdminAuthGroupDetailList( pAdminAuthGrpUuid );
            for( BizAdminAuthGrpDtlDTO rsAdminAuthGrpDtl : rsAdminAuthGroupDetailList ){

                BizAdminAuthMenuMappingDTO cBizAdminAuthMenuMappingDTO = BizAdminAuthMenuMappingDTO.builder()
                        .adminAuthUuid( rsAdminAuthGrpDtl.getAdminAuthUuid() )
                        .build();
                // 관리자 권한 상세 메뉴 매핑 정보 삭제
                cBizAdminAuthGrp.executeRemoveAdminAuthMenuMapping( pRegistId, cBizAdminAuthMenuMappingDTO );
            }

            // 관리자 권한 상세 정보 삭제
            cBizAdminAuthGrp.removeAdminAuthGrpDtlByAdminAuthGrpUuid(pRegistId, pAdminAuthGrpUuid );

            // 관리자 권한 그룹 삭제
            cBizAdminAuthGrp.executeDeleteAdminAuthGrp(pRegistId, cBizAdminAuthGrpDTO);
        }

        return ResRemoveAdminAuthGrpDTO.builder().build();
    }

    @Override
    public ResRemoveAdminAuthGrpDtlDTO removeAdminAuthGrpDtl(String pRegistId, ReqRemoveAdminAuthGrpDtlDTO pReqRemoveAdminAuthGrpDtlDTO) throws Exception {

        // 관리자 권한 그룹 고유ID
        String sAdminAuthGrpUuid = pReqRemoveAdminAuthGrpDtlDTO.getAdminAuthGrpUuid();

        for( String pAdminAuthUuid : pReqRemoveAdminAuthGrpDtlDTO.getAdminAuthGrpDtlList())
        {
            BizAdminAuthMenuMappingDTO cBizAdminAuthMenuMappingDTO = BizAdminAuthMenuMappingDTO.builder()
                    .adminAuthUuid( pAdminAuthUuid )
                    .build();
            // 관리자 권한 상세 메뉴 매핑 정보 삭제
            cBizAdminAuthGrp.executeRemoveAdminAuthMenuMapping( pRegistId, cBizAdminAuthMenuMappingDTO );

            BizAdminAuthGrpDtlDTO cBizAdminAuthGrpDtlDTO = BizAdminAuthGrpDtlDTO.builder()
                    .adminAuthGrpUuid( sAdminAuthGrpUuid )
                    .adminAuthUuid( pAdminAuthUuid )
                    .build();

            // 관리자 권한 상세 정보 삭제
            cBizAdminAuthGrp.executeDeleteAdminAuthGrpDtl(pAdminAuthUuid, cBizAdminAuthGrpDtlDTO);
        }


        return ResRemoveAdminAuthGrpDtlDTO.builder()
                .adminAuthGrpUuid( sAdminAuthGrpUuid )
                .build();
    }
}
