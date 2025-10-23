package com.daon.pjt.biz.common.fee.impl;

import com.daon.pjt.biz.common.fee.BizFee;
import com.daon.pjt.biz.common.fee.dto.BizFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizFeeMstDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeMstDTO;
import com.daon.pjt.biz.common.fee.mapper.BizFeeHisMapper;
import com.daon.pjt.biz.common.fee.mapper.BizFeeMstMapper;
import com.daon.pjt.core.utils.StringUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Slf4j
@Service
@RequiredArgsConstructor
public class BizFeeImpl implements BizFee {

    private final BizFeeMstMapper bizFeeMstMapper;
    private final BizFeeHisMapper bizFeeHisMapper;

    /**
     *
     * @param feeUuid : 수수료고유id
     * @return
     */
    @Override
    public BizFeeMstDTO findOne(String feeUuid) {
        BizSrchFeeMstDTO bizSrchFeeMstDTO = BizSrchFeeMstDTO.builder()
                .feeUuid(feeUuid)
                .build();
        return bizFeeMstMapper.selectOne(bizSrchFeeMstDTO);
    }

    /**
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    @Override
    public List<BizFeeMstDTO> findList(BizSrchFeeMstDTO bizSrchFeeMstDTO) {
        return bizFeeMstMapper.selectList(bizSrchFeeMstDTO);
    }

    /**
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    @Override
    public Integer count(BizSrchFeeMstDTO bizSrchFeeMstDTO) {
        return bizFeeMstMapper.count(bizSrchFeeMstDTO);
    }


    @Override
    public void executeSave(List<BizFeeMstDTO> listBizFeeMstDTO) {

    }

    /**
     *
     * @param bizFeeMstDTO
     */
    public void executeSave_origin(BizFeeMstDTO bizFeeMstDTO) {
        LocalDate sttDate = LocalDate.parse(bizFeeMstDTO.getFeeSttDt());
        LocalDate nowDate = LocalDate.now();
        if (StringUtils.isNull(bizFeeMstDTO.getFeeUuid())) { //신규 등록
            //수수료적용 시작일자 확인 - 내일부터만 등록 가능
            if (sttDate.isAfter(nowDate)) {
                //수수료적용 시작일자 확인 - 같은 날짜 등록 불가
                //수수료구분으로 목록 조회(수수료구분코드,결제수단구분코드,결제수단코드) - 날짜기준 앞/뒤/같은날짜 조회
                BizFeeMstDTO dupDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtDup(bizFeeMstDTO);
                BizFeeMstDTO preDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtPre(bizFeeMstDTO);
                BizFeeMstDTO postDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtPost(bizFeeMstDTO);

                if (dupDTO != null) {
                    throw new RuntimeException("[ERROR] 동일일자 건 존재");
                }

                //이전건 존재하면 처리
                if (preDTO != null) {
                    preDTO.setFeeStpDt(sttDate.minusDays(1).format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                    //이전 건 종료일세팅
                    this.executeModify(preDTO);
                    //이력
                    BizFeeHisDTO bizFeeHisIDTO = BizFeeHisDTO.builder()
                            .feeUuid(preDTO.getFeeUuid())
                            .changeTypCd("U")
                            .build();
                    this.executeAddHis(bizFeeHisIDTO);
                }


                //이후건 존재하면 처리
                if (postDTO != null) {
                    //신규건 종료일세팅 - 이후건시작일자-1
                    bizFeeMstDTO.setFeeStpDt(LocalDate.parse(postDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyyMMdd")).minusDays(1).format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                }
                //등록
                this.executeAdd(bizFeeMstDTO);
                //이력
                BizFeeHisDTO bizFeeHisDTO = BizFeeHisDTO.builder()
                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                        .changeTypCd("C")
                        .build();
                this.executeAddHis(bizFeeHisDTO);

            } else {
                throw new RuntimeException("[ERROR] 잘못된 시작일자");
            }
        } else {
            BizFeeMstDTO originDTO = this.findOne(bizFeeMstDTO.getFeeUuid());
            if (originDTO != null) {
                //수수료적용 시작일자 확인 - 내일부터만 수정 가능
                if (sttDate.isAfter(nowDate)) {
                    //수수료적용 시작일자 확인 - 같은 날짜 수정 불가
                    //수수료구분으로 목록 조회(수수료구분코드,결제수단구분코드,결제수단코드) - 날짜기준 앞/뒤/같은날짜 조회
                    BizFeeMstDTO dupDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtDup(bizFeeMstDTO);
                    BizFeeMstDTO preDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtPre(bizFeeMstDTO);
                    BizFeeMstDTO postDTO = bizFeeMstMapper.selectOneByTypCdAndSttDtPost(bizFeeMstDTO);

                    //수정하려는 건이 예정건인지 확인
                    if (LocalDate.parse(originDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyyMMdd")).isAfter(nowDate)) {

                        if (dupDTO != null) {
                            throw new RuntimeException("[ERROR] 동일일자 건 존재");
                        }

                        //이전건 존재하면 처리
                        if (preDTO != null) {
                            preDTO.setFeeStpDt(sttDate.minusDays(1).format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                            //이전 건 종료일세팅
                            this.executeModify(preDTO);
                            //이력
                            BizFeeHisDTO bizFeeHisIDTO = BizFeeHisDTO.builder()
                                    .feeUuid(preDTO.getFeeUuid())
                                    .changeTypCd("U")
                                    .build();
                            this.executeAddHis(bizFeeHisIDTO);
                        }

                        //이후건 존재하면 처리
                        if (postDTO != null) {
                            //수정건 종료일세팅 - 이후건시작일자-1
                            bizFeeMstDTO.setFeeStpDt(LocalDate.parse(postDTO.getFeeSttDt(), DateTimeFormatter.ofPattern("yyyyMMdd")).minusDays(1).format(DateTimeFormatter.ofPattern("yyyyMMdd")));
                        }

                        //수정
                        this.executeModify(bizFeeMstDTO);

                        //이력
                        BizFeeHisDTO bizFeeHisDTO = BizFeeHisDTO.builder()
                                .feeUuid(bizFeeMstDTO.getFeeUuid())
                                .changeTypCd("U")
                                .build();
                        this.executeAddHis(bizFeeHisDTO);
                    } else {
                        throw new RuntimeException("[ERROR] 적용예정 건 만 수정 가능");
                    }
                } else {
                    throw new RuntimeException("[ERROR] 잘못된 시작일자");
                }
            } else {
                throw new RuntimeException("[ERROR] 존재하지 않는 UUID");
            }
        }
    }

    /**
     *
     * @param bizFeeMstDTO
     */
    @Override
    public void executeAdd(BizFeeMstDTO bizFeeMstDTO) {
        bizFeeMstMapper.insert(bizFeeMstDTO);
    }

    /**
     *
     * @param bizFeeMstDTO
     */
    @Override
    public void executeModify(BizFeeMstDTO bizFeeMstDTO) {
        bizFeeMstMapper.update(bizFeeMstDTO);
    }

    /**
     *
     * @param feeUuid
     */
    @Override
    public void executeRemove(String feeUuid, String modrUuid) {
        BizFeeMstDTO removeDTO = BizFeeMstDTO.builder()
                .feeUuid(feeUuid)
                .modrUuid(modrUuid)
                .delYn("Y")
                .build();

        bizFeeMstMapper.update(removeDTO);
    }

    @Override
    public List<BizFeeHisDTO> findHisList(BizSrchFeeHisDTO bizSrchFeeHisDTO) {
        return bizFeeHisMapper.selectList(bizSrchFeeHisDTO);
    }

    @Override
    public Integer countHis(BizSrchFeeHisDTO bizSrchFeeHisDTO) {
        return bizFeeHisMapper.count(bizSrchFeeHisDTO);
    }

    @Override
    public void executeAddHis(BizFeeHisDTO bizFeeHisDTO) {
        bizFeeHisMapper.insert(bizFeeHisDTO);
    }

}
