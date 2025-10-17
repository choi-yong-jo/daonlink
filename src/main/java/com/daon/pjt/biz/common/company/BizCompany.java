package com.daon.pjt.biz.common.company;

import com.daon.pjt.biz.common.company.dto.BizCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;

import java.util.List;

public interface BizCompany {

    BizCompanyMstDTO findOne(String companyUuid);

    List<BizCompanyMstDTO> findList(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

    Integer count(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

    void executeSave(BizCompanyMstDTO bizCompanyMstDTO);

    void executeAdd(BizCompanyMstDTO bizCompanyMstDTO);

    void executeModify(BizCompanyMstDTO bizCompanyMstDTO);

    void executeRemove(String companyUuid);

    List<BizCompanyHisDTO> findHisList(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    Integer countHis(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    void executeAddHis(BizCompanyHisDTO bizCompanyHisDTO);
}
