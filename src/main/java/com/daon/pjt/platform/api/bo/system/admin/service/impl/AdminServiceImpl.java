package com.daon.pjt.platform.api.bo.system.admin.service.impl;

import com.daon.pjt.biz.common.admin.BizAdmin;
import com.daon.pjt.biz.common.admin.BizAdminAuthGrp;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.daon.pjt.core.utils.ConvertUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.system.admin.dto.AdminDetailDTO;
import com.daon.pjt.platform.api.bo.system.admin.dto.AdminListDTO;
import com.daon.pjt.platform.api.bo.system.admin.dto.req.*;
import com.daon.pjt.platform.api.bo.system.admin.dto.res.*;
import com.daon.pjt.platform.api.bo.system.admin.service.AdminService;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDTO;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDtlDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * AdminServiceImpl.java
 * 시스템 관리 > 관리자 관리 Service
 *
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final BizAdmin cBizAdmin;

    private final BizAdminAuthGrp cBizAdminAuthGrp;

    /**
     * 시스템 관리 > 관리자 관리 > 조회
     * 관리자 목록 조회
     * @param pReqAdminListDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminListDTO getAdminList(ReqAdminListDTO pReqAdminListDTO) throws Exception {
        String sOperation = LogUtils.getOperation( this.getClass(), "getAdminList" );
        LogUtils.info( sOperation, "pSrchAdminListDTO", pReqAdminListDTO);

        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminNm(pReqAdminListDTO.getSrchAdminNm())
                .srchAdminAuthGrpUuid(pReqAdminListDTO.getSrchAdminAuthGrpUuid())
                .offset(pReqAdminListDTO.getOffset())
                .limit(pReqAdminListDTO.getLimit())
                .build();

        // 관리자 목록 조회
        List<BizAdminDTO> rsBizAdminList = cBizAdmin.findList( srchBizAdminDTO );
        List<AdminListDTO> rsAdminList = new ArrayList<>();
        for (BizAdminDTO rsAdminDTO : rsBizAdminList) {
            AdminListDTO cAdminListDTO = (AdminListDTO) ConvertUtils.dataObjectToDataObject(rsAdminDTO, AdminListDTO.class);
            rsAdminList.add( cAdminListDTO );
        }
        Integer totalCount = cBizAdmin.count(srchBizAdminDTO);

        return ResAdminListDTO.builder()
                .adminList( rsAdminList )
                .totalCount(totalCount)
                .build();
    }


    /**
     * 시스템 관리 > 관리자 관리 > 조회 조건
     * 관리자 권한 그룹 목록 조회
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminAdminAuthGrpListDTO getAdminAuthGrpList() throws Exception {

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

        return ResAdminAdminAuthGrpListDTO.builder()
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
    public ResAdminAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(ReqAdminAdminAuthGrpDtlListDTO pReqAdminAuthGrpDtlListDTO) throws Exception {

        List<BizAdminAuthGrpDtlDTO> rsAdminAuthGrpDtlList = cBizAdminAuthGrp.findAdminAuthGroupDetailList( pReqAdminAuthGrpDtlListDTO.getAdminAuthGrpUuid() );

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

        return ResAdminAdminAuthGrpDtlListDTO.builder()
                .adminAuthGrpDtlList(alAdminAuthGrpDtlList)
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 관리자 상세 조회
     * @date 2025-08-18
     * @param pReqAdminDetailDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminDetailDTO getAdminDetail(ReqAdminDetailDTO pReqAdminDetailDTO) throws Exception {

        String sAdminUuid = pReqAdminDetailDTO.getSrchAdminUuid();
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
     * @param pReqSaveAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminSaveDTO saveAdmin(String pRegistId, ReqSaveAdminDTO pReqSaveAdminDTO) throws Exception {

        // email Full 주소
        String sEmailId = pReqSaveAdminDTO.getEmailId();
        String sEmailAddrCd = pReqSaveAdminDTO.getEmailAddrCd();
        String sFullEmailAddr = sEmailId + "@" + sEmailAddrCd;

        BizAdminDTO cBizAdminDTO = BizAdminDTO.builder()
                .adminUuid( pReqSaveAdminDTO.getAdminUuid() )
                .adminLoginId(pReqSaveAdminDTO.getAdminLoginId())
                .adminPw(pReqSaveAdminDTO.getAdminPw())
                .adminNm(pReqSaveAdminDTO.getAdminNm())
                .mobileNum(pReqSaveAdminDTO.getMobileNo())
                .emailRegTypCd( pReqSaveAdminDTO.getEmailRegTypeCd() )
                .emailId( pReqSaveAdminDTO.getEmailId() )
                .emailAddrCd( pReqSaveAdminDTO.getEmailAddrCd() )
                .fullEmailAddr( sFullEmailAddr )
                .faAuthYn( pReqSaveAdminDTO.getFaAuthYn() )
                .faAuthTypCd( pReqSaveAdminDTO.getFaAuthYn())
                .adminStatCd( pReqSaveAdminDTO.getAdminStatCd() )
                .adminAuthGrpUuid( pReqSaveAdminDTO.getAdminAuthGrpUuid())
                .adminAuthUuid( pReqSaveAdminDTO.getAdminAuthUuid() )
                .build();
        cBizAdmin.executeSaveAdmin(pRegistId,cBizAdminDTO);

        return ResAdminSaveDTO.builder()
                .adminUuid( cBizAdminDTO.getAdminUuid() )
                .build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * @param pRegistId
     * @param pReqRemoveAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminRemoveDTO removeAdmin(String pRegistId, ReqRemoveAdminDTO pReqRemoveAdminDTO) throws Exception {

        cBizAdmin.executeRemoveAdmin(pRegistId, pReqRemoveAdminDTO.getAdminUuidList());

        return ResAdminRemoveDTO.builder().build();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 관리자 로그인ID 중복 체크
     * 관리자 로그인ID 중복 체크
     * @param pReqAdminCheckDTO
     * @return
     * @throws Exception
     */
    @Override
    public ResAdminCheckDTO getAdminLoginIdCheck(ReqAdminCheckDTO pReqAdminCheckDTO) throws Exception {
        String sLoginId = pReqAdminCheckDTO.getAdminLoginId();
        BizAdminDTO rsBizAdminDTO = cBizAdmin.findOneByLoginId(sLoginId);

        boolean bFlag = false;
        if( rsBizAdminDTO != null )
            bFlag = true;

        return ResAdminCheckDTO.builder()
                .adminDuplicateYn(bFlag)
                .build();
    }
}
