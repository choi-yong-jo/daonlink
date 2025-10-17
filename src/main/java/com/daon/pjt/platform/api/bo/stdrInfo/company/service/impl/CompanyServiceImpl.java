package com.daon.pjt.platform.api.bo.stdrInfo.company.service.impl;

import com.daon.pjt.biz.common.company.BizCompany;
import com.daon.pjt.biz.common.company.dto.BizCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import com.daon.pjt.core.utils.ConvertUtils;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyChangeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyChangeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqSaveCompanyDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyChangeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanySaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.service.CompanyService;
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
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 * @since 2025-07-14
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final BizCompany bizCompany;

    @Override
    public ResCompanyListDTO getCompanyManageList(ReqCompanyListDTO reqCompanyListDTO) throws Exception {
        BizSrchCompanyMstDTO bizSrchCompanyMstDTO = BizSrchCompanyMstDTO.builder()
                .companyNm(reqCompanyListDTO.getSrchCompanyNm())
                .companyCd(reqCompanyListDTO.getSrchCompanyCd())
                .bizNum(reqCompanyListDTO.getSrchBizNum())
                .offset(reqCompanyListDTO.getOffset())
                .limit(reqCompanyListDTO.getLimit())
                .build();

        //목록 조회
        List<BizCompanyMstDTO> rsBizList = bizCompany.findList(bizSrchCompanyMstDTO);
        //목록건수 조회
        Integer rsCnt = bizCompany.count(bizSrchCompanyMstDTO);

        List<CompanyListDTO> rsCompanyList = new ArrayList<>();
        for (BizCompanyMstDTO rsBiz : rsBizList) {
            CompanyListDTO companyListDTO = (CompanyListDTO) ConvertUtils.dataObjectToDataObject(rsBiz, CompanyListDTO.class);
            rsCompanyList.add(companyListDTO);
        }

        return ResCompanyListDTO.builder()
                .totalCount(rsCnt)
                .companyList(rsCompanyList)
                .build();
    }

    @Override
    public ResCompanySaveDTO saveCompanyMng(String adminUuid, ReqSaveCompanyDTO reqSaveCompanyDTO) throws Exception {
        BizCompanyMstDTO bizCompanyMstDTO = BizCompanyMstDTO.builder()
                .companyUuid(reqSaveCompanyDTO.getCompanyUuid())
                .companyTypCd(reqSaveCompanyDTO.getCompanyTypCd())
                .companyCd(reqSaveCompanyDTO.getCompanyCd())
                .companyNm(reqSaveCompanyDTO.getCompanyNm())
                .bizNum(reqSaveCompanyDTO.getBizNum())
                .corpNum(reqSaveCompanyDTO.getCorpNum())
//                .industryCd(reqSaveCompanyDTO.get)
//                .bizTypCd(reqSaveCompanyDTO.get)
                .presidentNm(reqSaveCompanyDTO.getPresidentNm())
                .mainCallNum(reqSaveCompanyDTO.getMainCallNum())
                .companyZipCd(reqSaveCompanyDTO.getCompanyZipCd())
                .companyAddr(reqSaveCompanyDTO.getCompanyAddr())
                .companyDtlAddr(reqSaveCompanyDTO.getCompanyDtlAddr())
                .contractSttDt(reqSaveCompanyDTO.getContractSttDt())
                .contractStpDt(reqSaveCompanyDTO.getContractStpDt())
                .crtrUuid(adminUuid)
                .modrUuid(adminUuid)
                .build();
        //저장
        bizCompany.executeSave(bizCompanyMstDTO);

        return ResCompanySaveDTO.builder()
                .companyUuid(bizCompanyMstDTO.getCompanyUuid())
                .build();
    }

    @Override
    public ResCompanyDetailDTO getCompanyDetail(ReqCompanyDetailDTO reqCompanyDetailDTO) throws Exception {

        //목록 조회
        BizCompanyMstDTO rsBiz = bizCompany.findOne(reqCompanyDetailDTO.getSrchCompanyUuid());

        CompanyDetailDTO companyDetailDTO = new CompanyDetailDTO();
        if (rsBiz != null) {
            companyDetailDTO = (CompanyDetailDTO) ConvertUtils.dataObjectToDataObject(rsBiz, CompanyDetailDTO.class);
        }
//        CompanyDetailDTO companyDetailDTO = CompanyDetailDTO.builder()
//                .companyUuid(rsBiz.getCompanyUuid())
//                .companyTypCd(rsBiz.getCompanyTypCd())
//                .companyCd(rsBiz.getCompanyCd())
//                .companyNm(rsBiz.getCompanyNm())
//                .mainCallNum(rsBiz.getMainCallNum())
//                .bizNum(rsBiz.getBizNum())
//                .corpNum(rsBiz.getCorpNum())
//                .presidentNm(rsBiz.getPresidentNm())
//                .companyZipCd(rsBiz.getCompanyZipCd())
//                .companyAddr(rsBiz.getCompanyAddr())
//                .companyDtlAddr(rsBiz.getCompanyDtlAddr())
//                .contractSttDt(rsBiz.getContractSttDt())
//                .contractStpDt(rsBiz.getContractStpDt())
//                .build();

        return ResCompanyDetailDTO.builder()
                .companyDetail(companyDetailDTO)
                .build();
    }

    @Override
    public ResCompanyChangeHistoryListDTO getCompanyUpdateHistoryList(ReqCompanyChangeHistoryDTO reqCompanyChangeHistoryDTO) {
        BizSrchCompanyHisDTO bizSrchCompanyHisDTO = BizSrchCompanyHisDTO.builder()
                .companyUuid(reqCompanyChangeHistoryDTO.getSrchCompanyUuid())
                .sttDt(reqCompanyChangeHistoryDTO.getSrchHistoryStartDate())
                .stpDt(reqCompanyChangeHistoryDTO.getSrchHistoryEndDate())
                .offset(reqCompanyChangeHistoryDTO.getOffset())
                .limit(reqCompanyChangeHistoryDTO.getLimit())
                .build();

        //목록 조회
        List<BizCompanyHisDTO> rsBizList = bizCompany.findHisList(bizSrchCompanyHisDTO);
        //목록건수 조회
        Integer rsCnt = bizCompany.countHis(bizSrchCompanyHisDTO);

        List<CompanyChangeHistoryListDTO> rsCompanyHistoryList = new ArrayList<>();
        for (BizCompanyHisDTO rsBiz : rsBizList) {
            CompanyChangeHistoryListDTO companyHistoryListDTO = (CompanyChangeHistoryListDTO) ConvertUtils.dataObjectToDataObject(rsBiz, CompanyChangeHistoryListDTO.class);
            rsCompanyHistoryList.add(companyHistoryListDTO);
        }
        return ResCompanyChangeHistoryListDTO.builder()
                .totalCount(rsCnt)
                .companyChangeHistoryList(rsCompanyHistoryList)
                .build();
    }
}
