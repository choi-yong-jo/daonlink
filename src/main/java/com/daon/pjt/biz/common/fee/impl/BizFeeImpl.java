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

    /**
     *
     * @param bizFeeMstDTO
     */
    @Override
    public void executeSave(BizFeeMstDTO bizFeeMstDTO) {
        LocalDate sttDate = LocalDate.parse(bizFeeMstDTO.getFeeSttDt());
        LocalDate nowDate = LocalDate.now();
        if (StringUtils.isNull(bizFeeMstDTO.getFeeUuid())) { //신규
            //수수료적용 시작일자 확인
            if (sttDate.compareTo(nowDate) > 0) {
                List<BizFeeMstDTO> statList = bizFeeMstMapper.selectStatListByTypCd(bizFeeMstDTO);
                String feeUuidI = "";

                for (BizFeeMstDTO stat : statList) {
                    if ("S".equals(stat.getFeeStatCd())) {//수수료 적용예정 건 존재 확인
                        throw new RuntimeException("[ERROR] 적용예정 건 존재");
                    } else if ("I".equals(stat.getFeeStatCd())) { //수수료 적용중 건 존재 확인
                        feeUuidI = stat.getFeeUuid();
                    }
                }
                if (!"".equals(feeUuidI)) {
                    BizFeeMstDTO feeI = BizFeeMstDTO.builder()
                            .feeUuid(feeUuidI)
                            .modrUuid(bizFeeMstDTO.getModrUuid())
                            .feeStpDt(sttDate.minusDays(1).toString())
                            .build();
                    //적용중 건 종료일세팅
                    this.executeModify(feeI);

                    //이력
                    BizFeeHisDTO bizFeeHisIDTO = BizFeeHisDTO.builder()
                            .feeUuid(feeUuidI)
                            .changeTypCd("U")
                            .build();
                    this.executeAddHis(bizFeeHisIDTO);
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
            if (this.findOne(bizFeeMstDTO.getFeeUuid()) != null) {
                //수수료적용 시작일자 확인
                if (sttDate.compareTo(nowDate) > 0) {
                    List<BizFeeMstDTO> statList = bizFeeMstMapper.selectStatListByTypCd(bizFeeMstDTO);
                    String feeUuidI = "";
                    Boolean boolModify = false;
                    for (BizFeeMstDTO stat : statList) {
                        if ("S".equals(stat.getFeeStatCd())) {//수수료 적용예정 건 존재 확인
                            if (stat.getFeeUuid().equals(bizFeeMstDTO.getFeeUuid())) {//수정건이 적용예정 건 맞는지 확인

                                //수정
                                this.executeModify(bizFeeMstDTO);

                                //이력
                                BizFeeHisDTO bizFeeHisDTO = BizFeeHisDTO.builder()
                                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                                        .changeTypCd("U")
                                        .build();
                                this.executeAddHis(bizFeeHisDTO);
                                boolModify = true;
                            } else {
                                throw new RuntimeException("[ERROR] 적용예정 건 만 수정 가능");
                            }
                        } else if ("I".equals(stat.getFeeStatCd())) { //수수료 적용중 건 존재 확인
                            feeUuidI = stat.getFeeUuid();
                        }
                    }
                    if (boolModify && !"".equals(feeUuidI)) {
                        BizFeeMstDTO feeI = BizFeeMstDTO.builder()
                                .feeUuid(feeUuidI)
                                .modrUuid(bizFeeMstDTO.getModrUuid())
                                .feeStpDt(sttDate.minusDays(1).toString())
                                .build();
                        //종료일세팅
                        this.executeModify(feeI);

                        //이력
                        BizFeeHisDTO bizFeeHisIDTO = BizFeeHisDTO.builder()
                                .feeUuid(feeUuidI)
                                .changeTypCd("U")
                                .build();
                        this.executeAddHis(bizFeeHisIDTO);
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
    public void executeRemove(String feeUuid) {
        BizFeeMstDTO removeDTO = BizFeeMstDTO.builder()
                .feeUuid(feeUuid)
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
