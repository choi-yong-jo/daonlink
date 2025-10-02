package com.daon.pjt.biz.common.admin.mapper;

import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthGrpDtlDTO;
import com.daon.pjt.biz.common.admin.dto.BizAdminAuthMenuMappingDTO;
import com.daon.pjt.biz.common.admin.dto.SrchBizAdminDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizAdminAuthGrpMapper {

    /**
     * 관리자 권한 그룹 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDTO> findAdminAuthGrpList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 관리자 권한 그룹 상세 목록 조회
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthGrpDtlDTO> findAdminAuthGrpDtlList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;

    /**
     * 관리자 권한 메뉴 목록 조회
     * @date 2025-08-20
     * @param pSrchBizAdminDTO
     * @return
     * @throws Exception
     */
    List<BizAdminAuthMenuMappingDTO> findAdminAuthMenuMappingList(SrchBizAdminDTO pSrchBizAdminDTO) throws Exception;


    /**
     * 관리자 권한 그룹 등록
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDTO
     * @throws Exception
     */
    void insertAdminAuthGrpMst(BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;


    /**
     * 관리자 권한 그룹 수정
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDTO
     * @throws Exception
     */
    void updateAdminAuthGrpMst(BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;
    /**
     * 관리자 권한 그룹 삭제
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDTO
     * @throws Exception
     */
    void removeAdminAuthGrpMst(BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;

    /**
     * 관리자 권한 그룹 삭제
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDTO
     * @throws Exception
     */
    void deleteAdminAuthGrpMst(BizAdminAuthGrpDTO pBizAdminAuthGrpDTO) throws Exception;

    /**
     * 관리자 권한 그룹 상세 등록
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDtlDTO
     * @throws Exception
     */
    void insertAdminAuthGrpDtl(BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception;

    /**
     * 관리자 권한 그룹 상세 수정
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDtlDTO
     * @throws Exception
     */
    void updateAdminAuthGrpDtl(BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception;
    /**
     * 관리자 권한 그룹 상세 삭제
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDtlDTO
     * @throws Exception
     */
    void removeAdminAuthGrpDtl(BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception;
    /**
     * 관리자 권한 그룹 상세 삭제
     * @date 2025-08-22
     * @param pBizAdminAuthGrpDtlDTO
     * @throws Exception
     */
    void deleteAdminAuthGrpDtl(BizAdminAuthGrpDtlDTO pBizAdminAuthGrpDtlDTO) throws Exception;

    /**
     * 관리자 권한 그룹 매뉴 매핑 등록
     * @date 2025-08-22
     * @param pBizAdminAuthMenuMappingDTO
     * @throws Exception
     */
    void insertAuthMenuMpp(BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO) throws Exception;

    /**
     * 관리자 권한 그룹 매뉴 매핑 수정
     * @date 2025-08-22
     * @param pBizAdminAuthMenuMappingDTO
     * @throws Exception
     */
    void updateAuthMenuMpp(BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO) throws Exception;


    /**
     * 관리자 권한 그룹 매뉴 매핑 삭제
     * @date 2025-08-22
     * @param pBizAdminAuthMenuMappingDTO
     * @throws Exception
     */
    void deleteAuthMenuMpp(BizAdminAuthMenuMappingDTO pBizAdminAuthMenuMappingDTO) throws Exception;
}
