package com.ssg.pjt.biz.common.admin.impl;

import com.ssg.pjt.biz.common.admin.BizAdminAuthGrp;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.ssg.pjt.biz.common.admin.dto.BizAdminAuthMenuMappingDTO;
import com.ssg.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import com.ssg.pjt.biz.common.admin.mapper.BizAdminAuthGrpMapper;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.constant.ResultCode;
import com.ssg.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizAdminAuthGrpImpl implements BizAdminAuthGrp {

    private final BizAdminAuthGrpMapper cBizAdminAuthGrpMapper;

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDTO> findAdminAuthGroupList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception {
        return cBizAdminAuthGrpMapper.findAdminAuthGrpList(pSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception {
        return cBizAdminAuthGrpMapper.findAdminAuthGrpDtlList(pSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 상세 목록 조회
     * @param pAdminAuthGrpUuid : 관리자 권한 그룹 고유 ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthGrpDtlDTO> findAdminAuthGroupDetailList(String pAdminAuthGrpUuid) throws Exception {
        SrchBizAdminDTO srchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpUuid( pAdminAuthGrpUuid )
                .build();

        return this.findAdminAuthGroupDetailList( srchBizAdminDTO );
    }

    /**
     * 관리자 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @param adminAuthGrpUuid  : 관리자 권한 그룹 고유ID
     * @param adminAuthUuid  : 관리자 권한 고유ID
     * @param menuDept : 메뉴DEPT
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthMenuMappingDTO> findAdminAuthMenuMappingList(String adminAuthGrpUuid, String adminAuthUuid, int menuDept) throws Exception {

        SrchBizAdminDTO cSrchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpUuid( adminAuthGrpUuid )
                .srchAdminAuthUuid(adminAuthUuid)
                .srchMenuDept(menuDept)
                .build();

        return cBizAdminAuthGrpMapper.findAdminAuthMenuMappingList(cSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @param pAdminAuthGrpUuid : 관리자 권한 그룹 고유ID
     * @param pAdminAuthUuid : 관리자 권한 고유ID
     * @param pUpperMenuUuid  : 메뉴 고유ID
     * @return
     * @throws Exception
     */
    @Override
    public List<BizAdminAuthMenuMappingDTO> findAdminAuthMenuMappingList(String pAdminAuthGrpUuid, String pAdminAuthUuid, String pUpperMenuUuid) throws Exception {
        SrchBizAdminDTO cSrchBizAdminDTO = SrchBizAdminDTO.builder()
                .srchAdminAuthGrpUuid( pAdminAuthGrpUuid )
                .srchAdminAuthUuid( pAdminAuthUuid )
                .srchUpperMenuUuid( pUpperMenuUuid )
                .build();

        return cBizAdminAuthGrpMapper.findAdminAuthMenuMappingList(cSrchBizAdminDTO);
    }

    /**
     * 관리자 권한 그룹 져장 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminAuthGrpDTO executeSaveAdminAuthGrp(String pRegistId, BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception {

        String sAdminAuthGrpUuid = pBizAdminAuthGrpDTO.getAdminAuthGrpUuid();

        // 등록/수정자 id 설정
        pBizAdminAuthGrpDTO.setRegistId( pRegistId );

        if( StringUtils.isNull(sAdminAuthGrpUuid) ) {
            cBizAdminAuthGrpMapper.insertAdminAuthGrpMst(pBizAdminAuthGrpDTO);
        } else {
            cBizAdminAuthGrpMapper.updateAdminAuthGrpMst(pBizAdminAuthGrpDTO);
        }

        return pBizAdminAuthGrpDTO;
    }



    /**
     * 관리자 권한 그룹 삭제 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDTO
     * @return
     * @throws Exception
     */
    @Override
    public void executeDeleteAdminAuthGrp(String pRegistId, BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception {




        pBizAdminAuthGrpDTO.setRegistId( pRegistId );
        cBizAdminAuthGrpMapper.deleteAdminAuthGrpMst(pBizAdminAuthGrpDTO);
    }



    /**
     * 관리자 권한 그룹 상세 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminAuthGrpDtlDTO executeSaveAdminAuthGrpDtl(String pRegistId, BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception {
        String sAdminAuthUuid = pBizAdminAuthGrpDtlDTO.getAdminAuthUuid();

        // 등록/수정자 id 설정
        pBizAdminAuthGrpDtlDTO.setRegistId( pRegistId );

        if( StringUtils.isNull(sAdminAuthUuid) ) {
            cBizAdminAuthGrpMapper.insertAdminAuthGrpDtl(pBizAdminAuthGrpDtlDTO);
        } else {
            cBizAdminAuthGrpMapper.updateAdminAuthGrpDtl(pBizAdminAuthGrpDtlDTO);
        }

        return pBizAdminAuthGrpDtlDTO;
    }


    /**
     * 관리자 권한 그룹 상세 삭제 처리
     * @param pRegistId
     * @param pBizAdminAuthGrpDtlDTO
     * @return
     * @throws Exception
     */
    @Override
    public void executeDeleteAdminAuthGrpDtl(String pRegistId, BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception {
        pBizAdminAuthGrpDtlDTO.setRegistId( pRegistId );
        cBizAdminAuthGrpMapper.deleteAdminAuthGrpDtl(pBizAdminAuthGrpDtlDTO);
    }

    /**
     * 관리자 권한 그룹 상세 삭제 처리
     * @param pRegistId
     * @param pAdminAuthGrpUuid
     * @return
     * @throws Exception
     */
    @Override
    public void removeAdminAuthGrpDtlByAdminAuthGrpUuid(String pRegistId, String pAdminAuthGrpUuid) throws Exception {
        BizAdminAuthGrpDtlDTO cBizAdminAuthGrpDtlDTO = BizAdminAuthGrpDtlDTO.builder()
                .adminAuthGrpUuid(pAdminAuthGrpUuid)
                .build();
        this.executeDeleteAdminAuthGrpDtl(pRegistId, cBizAdminAuthGrpDtlDTO);
    }

    /**
     * 관리자 권한 그룹 메뉴 매핑 저장 처리
     * @param pRegistId
     * @param pBizAdminAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminAuthMenuMappingDTO executeSaveAdminAuthMenuMapping(String pRegistId, BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO) throws Exception {

        String sAdminAuthMenuMppUuid = pBizAdminAuthMenuMappingDTO.getAdminAuthMenuMppUuid();

        pBizAdminAuthMenuMappingDTO.setRegistId( pRegistId );
        if( StringUtils.isNull(sAdminAuthMenuMppUuid) ) {
            cBizAdminAuthGrpMapper.insertAuthMenuMpp(pBizAdminAuthMenuMappingDTO);
        }
        else
        {
            cBizAdminAuthGrpMapper.updateAuthMenuMpp(pBizAdminAuthMenuMappingDTO);
        }

        return pBizAdminAuthMenuMappingDTO;
    }


    /**
     * 관리자 권한 그룹 메뉴 매핑 삭제 처리
     * @param pRegistId
     * @param pBizAdminAuthMenuMappingDTO
     * @return
     * @throws Exception
     */
    @Override
    public BizAdminAuthMenuMappingDTO executeRemoveAdminAuthMenuMapping(String pRegistId, BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO) throws Exception {

        cBizAdminAuthGrpMapper.deleteAuthMenuMpp(pBizAdminAuthMenuMappingDTO);

        return pBizAdminAuthMenuMappingDTO;
    }
}
