package com.ssg.pjt.platform.backoffice.api.system.admin.service.impl;

import com.ssg.pjt.biz.common.admin.BizAdmin;
import com.ssg.pjt.biz.common.admin.BizAdminAuthGrp;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.ssg.pjt.core.utils.ConvertUtils;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.admin.service.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final BizAdmin cBizAdmin;

    private final BizAdminAuthGrp cBizAdminAuthGrp;

    /**
     * 시스템 관리 > 관리자 관리 > 조회
     * 관리자 목록 조회
     * @param pSrchAdminListDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminListDTO getAdminList(SrchAdminListDTO pSrchAdminListDTO) throws Exception {
        String sOperation = LogUtils.getOperation( this.getClass(), "getAdminList" );
        LogUtils.info( sOperation, "pSrchAdminListDTO", pSrchAdminListDTO );

        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminNm(pSrchAdminListDTO.getSrchAdminNm())
                .srchAdminAuthGrpUuid(pSrchAdminListDTO.getSrchAdminAuthGrpUuid())
                .build();

        // 관리자 목록 조회
        List<BizAdminDTO> rsBizAdminList = cBizAdmin.findList( srchBizAdminDTO );

        List<AdminListDTO> rsAdminList = new ArrayList<>();
        for (BizAdminDTO rsAdminDTO : rsBizAdminList) {
            AdminListDTO cAdminListDTO = (AdminListDTO) ConvertUtils.dataObjectToDataObject(rsAdminDTO, AdminListDTO.class);
            rsAdminList.add( cAdminListDTO );
        }

        return ResAdminListDTO.builder()
                .adminList( rsAdminList )
                .build();
    }


    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 목록 조회
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthGrpListDTO getAdminAuthGrpList() throws Exception {

        SrchBizAdminDTO cSrchBizAdminDTO = SrchBizAdminDTO.builder().build();

        List<BizAdminAuthGrpDTO> rsAdminAuthGrpList = cBizAdminAuthGrp.findAdminAuthGroupList(cSrchBizAdminDTO);
        List<AdminAuthGrpDTO> alAdminList = new ArrayList<>();

        for( BizAdminAuthGrpDTO rsDTO : rsAdminAuthGrpList){
            AdminAuthGrpDTO cAdminAuthGrpDTO = AdminAuthGrpDTO.builder()
                    .adminAuthGrpUuid(rsDTO.getAdminAuthGrpUuid())
                    .adminAuthGrpNm(rsDTO.getAdminAuthGrpNm())
                    .adminAuthGrpDesc(rsDTO.getAdminAuthGrpDesc())
                    .build();
            alAdminList.add( cAdminAuthGrpDTO );
        }

        return ResAdminAuthGrpListDTO.builder()
                .adminAuthGrpList(alAdminList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 상세 목록 조회
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(SrchAdminAuthGrpDtlDTO pSrchAdminAuthGrpDtlDTO) throws Exception {

        List<BizAdminAuthGrpDtlDTO> rsAdminAuthGrpDtlList = cBizAdminAuthGrp.findAdminAuthGroupDetailList( pSrchAdminAuthGrpDtlDTO.getSrchAdminAuthGrpUuid() );

        List<AdminAuthGrpDtlDTO> alAdminAuthGrpDtlList = new ArrayList<>();

        for( BizAdminAuthGrpDtlDTO rsDTO : rsAdminAuthGrpDtlList){
            AdminAuthGrpDtlDTO cAdminAuthGrpDtlDTO = AdminAuthGrpDtlDTO.builder()
                    .adminAuthUuid(rsDTO.getAdminAuthUuid())
                    .adminAuthGrpUuid(rsDTO.getAdminAuthGrpUuid())
                    .adminAuthNm(rsDTO.getAdminAuthNm())
                    .adminAuthDesc(rsDTO.getAdminAuthDesc())
                    .build();
            alAdminAuthGrpDtlList.add( cAdminAuthGrpDtlDTO );
        }

        return ResAdminAuthGrpDtlListDTO.builder()
                .adminAuthGrpDtlList(alAdminAuthGrpDtlList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 관리자 상세 조회
     * @date 2025-08-18
     * @param pSrchAdminDetailDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminDetailDTO getAdminDetail(SrchAdminDetailDTO pSrchAdminDetailDTO) throws Exception {

        String sAdminUuid = pSrchAdminDetailDTO.getSrchAdminUuid();
        BizAdminDTO rsBizAdminDTO = cBizAdmin.findOneByAdminMstUUID( sAdminUuid );

//        AdminDetailDTO cAdminDetailDTO = (AdminDetailDTO) ConvertUtils.dataObjectToDataObject( rsBizAdminDTO, AdminDetailDTO.class);
        AdminDetailDTO cAdminDetailDTO = AdminDetailDTO.builder()
                .adminUuid( rsBizAdminDTO.getAdminUuid() )
                .adminNm( rsBizAdminDTO.getAdminNm() )
                .adminLoginId( rsBizAdminDTO.getAdminLoginId() )
                .adminStatCd( rsBizAdminDTO.getAdminStatCd() )
                .adminAuthGrpUuid( rsBizAdminDTO.getAdminAuthGrpUuid() )
                .adminAuthUuid( rsBizAdminDTO.getAdminAuthUuid() )
                .mobileNo( rsBizAdminDTO.getMobileNum() )
                .faAuthYn( rsBizAdminDTO.getFaAuthYn() )
                .emailId( rsBizAdminDTO.getEmailId() )
                .emailAddrCd( rsBizAdminDTO.getEmailAddrCd() )
                .emailRegTypeCd( rsBizAdminDTO.getEmailRegTypCd() )
                .build();


        return ResAdminDetailDTO.builder()
                .adminDetail(cAdminDetailDTO)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정
     * @param pRegistId
     * @param pAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminSaveDTO saveAdmin(String pRegistId, AdminDTO pAdminDTO) throws Exception {

        // email Full 주소
        String sEmailId = pAdminDTO.getEmailId();
        String sEmailAddrCd = pAdminDTO.getEmailAddrCd();
        String sFullEmailAddr = sEmailId + "@" + sEmailAddrCd;

        BizAdminDTO cBizAdminDTO = BizAdminDTO.builder()
//                .adminUuid( pAdminDTO.getAdminUuid() )
                .adminLoginId(pAdminDTO.getAdminLoginId())
                .adminPw(pAdminDTO.getAdminPw())
                .adminNm(pAdminDTO.getAdminNm())
                .mobileNum(pAdminDTO.getMobileNo())
                .emailRegTypCd( pAdminDTO.getEmailRegTypeCd() )
                .emailId( pAdminDTO.getEmailId() )
                .emailAddrCd( pAdminDTO.getEmailAddrCd() )
                .fullEmailAddr( sFullEmailAddr )
                .faAuthYn( pAdminDTO.getFaAuthYn() )
                .faAuthTypCd( pAdminDTO.getFaAuthYn())
                .adminStatCd( pAdminDTO.getAdminStatCd() )
                .adminAuthGrpUuid( pAdminDTO.getAdminAuthGrpUuid())
                .adminAuthUuid( pAdminDTO.getAdminAuthUuid() )
                .build();
        cBizAdmin.executeSaveAdmin(pRegistId,cBizAdminDTO);

        return ResAdminSaveDTO.builder()
                .adminUuid( cBizAdminDTO.getAdminUuid() )
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * @param pRegistId
     * @param pAdminRemoveDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminRemoveDTO removeAdmin(String pRegistId, AdminRemoveDTO pAdminRemoveDTO) throws Exception {

        cBizAdmin.executeRemoveAdmin(pRegistId,pAdminRemoveDTO.getAdminUuidList());

        return ResAdminRemoveDTO.builder().build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 관리자 로그인ID 중복 체크
     * 관리자 로그인ID 중복 체크
     * @param pAdminCheckDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminCheckDTO getAdminLoginIdCheck(AdminCheckDTO pAdminCheckDTO) throws Exception {
        String sLoginId = pAdminCheckDTO.getAdminLoginId();
        BizAdminDTO rsBizAdminDTO = cBizAdmin.findOneByLoginId(sLoginId);

        boolean bFlag = false;
        if( rsBizAdminDTO != null )
            bFlag = true;

        return ResAdminCheckDTO.builder()
                .adminDuplicateYn(bFlag)
                .build();
    }
}
