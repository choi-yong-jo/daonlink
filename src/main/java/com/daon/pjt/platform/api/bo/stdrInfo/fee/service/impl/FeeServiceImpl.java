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
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeSaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeSaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeSaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.service.FeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
    public ResFeeSaveDTO saveFeeMng(String adminUuid, ReqFeeSaveDTO reqSaveFeeDTO) throws Exception {
//        List<BizFeeMstDTO> listBizFeeMstDTO = new ArrayList<>();
        List<String> feeUuidList = new ArrayList<>();

        if (reqSaveFeeDTO.getFeeSaveList().isEmpty()) {
            throw new RuntimeException("[ERROR] 요청 데이터가 없음");
        }
        Integer cntData = 0;
        String companyUuid = reqSaveFeeDTO.getFeeSaveList().get(0).getCompanyUuid();

        BizSrchFeeMstDTO srchDTO = BizSrchFeeMstDTO.builder()
                .companyUuid(companyUuid)
                .build();
        //검증을 위한 최신데이터 조회
        List<BizFeeMstDTO> exsData = bizFee.findList(srchDTO);

        Integer idxSave = -1;
        for (FeeSaveDTO saveDTO : reqSaveFeeDTO.getFeeSaveList()) {
            idxSave++;
            //검증을 위한 날짜 파싱
            LocalDate saveStartDate = LocalDate.parse(saveDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            LocalDate saveStopDate = LocalDate.parse(saveDTO.getFeeStpDt(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            //신규건 제외한 카운트
            if (!"C".equals(saveDTO.getFlag())) {
                cntData++;
            }
            if (!companyUuid.equals(saveDTO.getCompanyUuid())) {
                throw new RuntimeException("[ERROR] 다른 업체 수수료 존재");
            }
            if (saveDTO.getFlag() == null || saveDTO.getFlag().isEmpty()) {
                boolean boolCheck = false;
                for (BizFeeMstDTO exsDTO : exsData) {

                    //검증을 위한 날짜 파싱
                    LocalDate exsStartDate = LocalDate.parse(exsDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyyMMdd"));
                    LocalDate exsStopDate = LocalDate.parse(exsDTO.getFeeStpDt(), DateTimeFormatter.ofPattern("yyyyMMdd"));
                    log.info("getFeeUuid:{}/{}", saveDTO.getFeeUuid(), exsDTO.getFeeUuid());
                    log.info("getCompanyUuid:{}/{}", saveDTO.getCompanyUuid(), exsDTO.getCompanyUuid());
                    log.info("getFeeTypCd:{}/{}", saveDTO.getFeeTypCd(), exsDTO.getFeeTypCd());
                    log.info("getPayMethodTypCd:{}/{}", saveDTO.getPayMethodTypCd(), exsDTO.getPayMethodTypCd());
                    log.info("getPayMethodCd:{}/{}", saveDTO.getPayMethodCd(), exsDTO.getPayMethodCd());
                    log.info("getFeeAmtTypCd:{}/{}", saveDTO.getFeeAmtTypCd(), exsDTO.getFeeAmtTypCd());
                    log.info("getFeeVal:{}/{}", saveDTO.getFeeVal(), exsDTO.getFeeVal());
                    log.info("getFeeSttDt:{}/{}", saveDTO.getFeeSttDt(), exsDTO.getFeeSttDt());
                    log.info("getFeeStpDt:{}/{}", saveDTO.getFeeStpDt(), exsDTO.getFeeStpDt());
                    if (saveDTO.getFeeUuid().equals(exsDTO.getFeeUuid())) {
                        if (saveDTO.getCompanyUuid().equals(exsDTO.getCompanyUuid())
                                && saveDTO.getFeeTypCd().equals(exsDTO.getFeeTypCd())
                                && saveDTO.getPayMethodTypCd().equals(exsDTO.getPayMethodTypCd())
                                && saveDTO.getPayMethodCd().equals(exsDTO.getPayMethodCd())
                                && saveDTO.getFeeAmtTypCd().equals(exsDTO.getFeeAmtTypCd())
                                && saveDTO.getFeeMinAmt().equals(exsDTO.getFeeMinAmt())
                                && saveDTO.getFeeVal().equals(exsDTO.getFeeVal())
                                && saveStartDate.equals(exsStartDate)
                                && saveStopDate.equals(exsStopDate)
                        ) {
                            boolCheck = true;
                        }
                    }
                }
                if (!boolCheck) {
                    throw new RuntimeException("[ERROR] 최신 데이터가 아닙니다.");
                }
            }
            if (!"D".equals(saveDTO.getFlag())) {
                Integer idxCompare = -1;
                for (FeeSaveDTO compareDTO : reqSaveFeeDTO.getFeeSaveList()) {
                    idxCompare++;
                    //검증을 위한 날짜 파싱
                    LocalDate compareStartDate = LocalDate.parse(compareDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                    LocalDate compareStopDate = LocalDate.parse(compareDTO.getFeeStpDt(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));

                    log.info("getFeeTypCd:{}/{}", saveDTO.getFeeTypCd(), compareDTO.getFeeTypCd());
                    log.info("getPayMethodTypCd:{}/{}", saveDTO.getPayMethodTypCd(), compareDTO.getPayMethodTypCd());
                    log.info("getPayMethodCd:{}/{}", saveDTO.getPayMethodCd(), compareDTO.getPayMethodCd());
                    log.info("idx:{}/{}", idxSave.toString(), idxCompare.toString());
                    if (!"D".equals(compareDTO.getFlag())) {
                        //동일구분건이면서 자신제외
                        if (saveDTO.getFeeTypCd().equals(compareDTO.getFeeTypCd())
                                && saveDTO.getPayMethodTypCd().equals(compareDTO.getPayMethodTypCd())
                                && saveDTO.getPayMethodCd().equals(compareDTO.getPayMethodCd())
                                && !idxSave.equals(idxCompare)) {
                            //공통 검증 - 겹치는 기간 없어야함
                            //시작일자가 비교대상의 시작일이나 종료일과 같으면 에러
                            if (saveStartDate.isEqual(compareStartDate) || saveStartDate.isEqual(compareStopDate)) {
                                throw new RuntimeException("[ERROR] 날짜 겹침 오류");
                            }
                            //시작일자가 비교대상의 시작일과 종료일의 사이에 있으면 에러
                            if (saveStartDate.isAfter(compareStartDate)
                                    && saveStartDate.isBefore(compareStopDate)) {
                                throw new RuntimeException("[ERROR] 날짜 겹침 오류");
                            }
                            //종료일자가 비교대상의 시작일이나 종료일과 같으면 에러
                            if (saveStopDate.isEqual(compareStartDate) || saveStopDate.isEqual(compareStopDate)) {
                                throw new RuntimeException("[ERROR] 날짜 겹침 오류");
                            }
                            //종료일자가 비교대상의 시작일과 종료일의 사이에 있으면 에러
                            if (saveStopDate.isAfter(compareStartDate)
                                    && saveStopDate.isBefore(compareStopDate)) {
                                throw new RuntimeException("[ERROR] 날짜 겹침 오류");
                            }
                        }
                    }
                }
            }
        }

        //총 건수 검증
        if (!cntData.equals(exsData.size())) {
            throw new RuntimeException("[ERROR] 요청 건수 오류");
        }

        reqSaveFeeDTO.getFeeSaveList().forEach(feeSaveDTO -> {
            BizFeeMstDTO bizFeeMstDTO = BizFeeMstDTO.builder()
                    .feeUuid(feeSaveDTO.getFeeUuid())
                    .companyUuid(feeSaveDTO.getCompanyUuid())
                    .feeSeq(feeSaveDTO.getFeeSeq())
                    .feeGrpCd(feeSaveDTO.getFeeGrpCd())
                    .feeTypCd(feeSaveDTO.getFeeTypCd())
                    .payMethodTypCd(feeSaveDTO.getPayMethodTypCd())
                    .payMethodCd(feeSaveDTO.getPayMethodCd())
                    .feeAmtTypCd(feeSaveDTO.getFeeAmtTypCd())
                    .feeMinAmt(feeSaveDTO.getFeeMinAmt())
                    .feeVal(feeSaveDTO.getFeeVal())
                    .feeSttDt(feeSaveDTO.getFeeSttDt())
                    .feeStpDt(feeSaveDTO.getFeeStpDt())
                    .crtrUuid(adminUuid)
                    .modrUuid(adminUuid)
                    .build();

            if ("C".equals(feeSaveDTO.getFlag())) {
                //등록
                bizFee.executeAdd(bizFeeMstDTO);
                //이력
                BizFeeHisDTO hisDTO = BizFeeHisDTO.builder()
                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                        .changeTypCd("C")
                        .build();
                bizFee.executeAddHis(hisDTO);
                feeUuidList.add(bizFeeMstDTO.getFeeUuid());

            } else if ("U".equals(feeSaveDTO.getFlag())) {
                //수정
                bizFee.executeModify(bizFeeMstDTO);
                //이력
                BizFeeHisDTO hisDTO = BizFeeHisDTO.builder()
                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                        .changeTypCd("U")
                        .build();
                bizFee.executeAddHis(hisDTO);
                feeUuidList.add(bizFeeMstDTO.getFeeUuid());

            } else if ("D".equals(feeSaveDTO.getFlag())) {
                //삭제
                bizFee.executeRemove(bizFeeMstDTO.getFeeUuid(), adminUuid);
                //이력
                BizFeeHisDTO hisDTO = BizFeeHisDTO.builder()
                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                        .changeTypCd("D")
                        .build();
                bizFee.executeAddHis(hisDTO);
                feeUuidList.add(bizFeeMstDTO.getFeeUuid());

            } else {
                //플래그없는건은 저장안함
            }

        });

        return ResFeeSaveDTO.builder()
                .feeUuidList(feeUuidList)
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
