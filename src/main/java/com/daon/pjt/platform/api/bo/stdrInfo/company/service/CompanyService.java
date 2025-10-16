package com.daon.pjt.platform.api.bo.stdrInfo.company.service;

import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqSaveCompanyDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanySaveDTO;

public interface CompanyService {

    ResCompanyListDTO getCompanyManageList(ReqCompanyListDTO reqCompanyListDTO) throws Exception;

    ResCompanySaveDTO saveCompanyMng(ReqSaveCompanyDTO reqSaveCompanyDTO) throws Exception;

    ResCompanyDetailDTO getCompanyDetail(ReqCompanyDetailDTO reqCompanyDetailDTO) throws Exception;
}
