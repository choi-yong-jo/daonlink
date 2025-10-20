package com.daon.pjt.platform.api.bo.stdrInfo.fee.service.impl;

import com.daon.pjt.biz.common.fee.BizFee;
import com.daon.pjt.biz.common.fee.dto.BizFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizFeeMstDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeMstDTO;
import com.daon.pjt.core.utils.ConvertUtils;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqSaveFeeDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeSaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.service.FeeService;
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
public class FeeServiceImpl implements FeeService {

    private final BizFee bizFee;

    @Override
    public ResFeeListDTO getFeeManageList(ReqFeeListDTO reqFeeListDTO) throws Exception {
        BizSrchFeeMstDTO bizSrchFeeMstDTO = BizSrchFeeMstDTO.builder()
                .companyUuid(reqFeeListDTO.getSrchCompanyUuid())
                .offset(reqFeeListDTO.getOffset())
                .limit(reqFeeListDTO.getLimit())
                .build();

        //목록 조회
        List<BizFeeMstDTO> rsBizList = bizFee.findList(bizSrchFeeMstDTO);
        //목록건수 조회
        Integer rsCnt = bizFee.count(bizSrchFeeMstDTO);

        List<FeeListDTO> rsFeeList = new ArrayList<>();
        for (BizFeeMstDTO rsBiz : rsBizList) {
            FeeListDTO feeListDTO = (FeeListDTO) ConvertUtils.dataObjectToDataObject(rsBiz, FeeListDTO.class);
            rsFeeList.add(feeListDTO);
        }

        return ResFeeListDTO.builder()
                .totalCount(rsCnt)
                .feeList(rsFeeList)
                .build();
    }

    @Override
    public ResFeeSaveDTO saveFeeMng(String adminUuid, ReqSaveFeeDTO reqSaveFeeDTO) throws Exception {
        BizFeeMstDTO bizFeeMstDTO = BizFeeMstDTO.builder()
                .feeUuid(reqSaveFeeDTO.getFeeUuid())
                .companyUuid(reqSaveFeeDTO.getCompanyUuid())
                .feeSeq(reqSaveFeeDTO.getFeeSeq())
                .feeGrpCd(reqSaveFeeDTO.getFeeGrpCd())
                .feeTypCd(reqSaveFeeDTO.getFeeTypCd())
                .payMethodTypCd(reqSaveFeeDTO.getPayMethodTypCd())
                .payMethodCd(reqSaveFeeDTO.getPayMethodCd())
                .feeAmtTypCd(reqSaveFeeDTO.getFeeAmtTypCd())
                .feeMinAmt(reqSaveFeeDTO.getFeeMinAmt())
                .feeVal(reqSaveFeeDTO.getFeeVal())
                .feeSttDt(reqSaveFeeDTO.getFeeSttDt())
                .feeStpDt(reqSaveFeeDTO.getFeeStpDt())
                .crtrUuid(adminUuid)
                .modrUuid(adminUuid)
                .build();
        //저장
        bizFee.executeSave(bizFeeMstDTO);

        return ResFeeSaveDTO.builder()
                .feeUuid(bizFeeMstDTO.getFeeUuid())
                .build();
    }

    @Override
    public ResFeeDetailDTO getFeeDetail(ReqFeeDetailDTO reqFeeDetailDTO) throws Exception {

        //목록 조회
        BizFeeMstDTO rsBiz = bizFee.findOne(reqFeeDetailDTO.getSrchFeeUuid());

        FeeDetailDTO feeDetailDTO = new FeeDetailDTO();
        if (rsBiz != null) {
            feeDetailDTO = (FeeDetailDTO) ConvertUtils.dataObjectToDataObject(rsBiz, FeeDetailDTO.class);
        }

        return ResFeeDetailDTO.builder()
                .feeDetail(feeDetailDTO)
                .build();
    }

    @Override
    public ResFeeHistoryListDTO getFeeHistoryList(ReqFeeHistoryDTO reqFeeHistoryDTO) {
        BizSrchFeeHisDTO bizSrchFeeHisDTO = BizSrchFeeHisDTO.builder()
                .companyUuid(reqFeeHistoryDTO.getSrchCompanyUuid())
                .offset(reqFeeHistoryDTO.getOffset())
                .limit(reqFeeHistoryDTO.getLimit())
                .build();

        //목록 조회
        List<BizFeeHisDTO> rsBizList = bizFee.findHisList(bizSrchFeeHisDTO);
        //목록건수 조회
        Integer rsCnt = bizFee.countHis(bizSrchFeeHisDTO);

        List<FeeHistoryListDTO> rsFeeHistoryList = new ArrayList<>();
        for (BizFeeHisDTO rsBiz : rsBizList) {
            FeeHistoryListDTO feeHistoryListDTO = (FeeHistoryListDTO) ConvertUtils.dataObjectToDataObject(rsBiz, FeeHistoryListDTO.class);
            rsFeeHistoryList.add(feeHistoryListDTO);
        }
        return ResFeeHistoryListDTO.builder()
                .totalCount(rsCnt)
                .feeHistoryList(rsFeeHistoryList)
                .build();
    }
}
