package com.daon.pjt.biz.common.company;

import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;

import java.util.List;

public interface BizCompany {

    BizCompanyMstDTO findOne(String pCompanyUuid);

    List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO);

    Integer count(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO);

    void executeSave(BizCompanyMstDTO pBizCompanyMstDTO);

    void executeAdd(BizCompanyMstDTO pBizCompanyMstDTO);

    void executeModify(BizCompanyMstDTO pBizCompanyMstDTO);

    void executeRemove(String pCompanyUuid);
}
