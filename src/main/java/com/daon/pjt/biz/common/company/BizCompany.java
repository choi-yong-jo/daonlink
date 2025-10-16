package com.daon.pjt.biz.common.company;

import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.core.config.exception.BizServiceException;

import java.util.List;

public interface BizCompany {

    /**
     * 업체관리 마스터 단건 조회
     *
     * @param pCompanyUuid : 업체고유id
     * @return BizCompanyMstDTO
     * @throws Exception
     */
    BizCompanyMstDTO findOne(String pCompanyUuid) throws Exception;

    /**
     * 업체관리 마스터 목록 조회
     *
     * @param pBizSrchCompanyMstDTO
     * @return List<BizCompanyMstDTO>
     * @throws Exception
     */
    List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO) throws Exception;

    /**
     * 업체관리 마스터 전체 목록 조회
     *
     * @return List<BizCompanyMstDTO>
     * @throws Exception
     */
    List<BizCompanyMstDTO> findAllList() throws Exception;


    void executeSave(String pRegistId, List<String> pAdminUuidList) throws BizServiceException;

}
