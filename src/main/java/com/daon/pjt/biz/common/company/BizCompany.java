package com.daon.pjt.biz.common.company;

import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.core.extend.BizBaseService;

public interface BizCompany extends BizBaseService<BizCompanyMstDTO, BizSrchCompanyMstDTO> {
    void executeSave(BizCompanyMstDTO pBizCompanyMstDTO);
}
