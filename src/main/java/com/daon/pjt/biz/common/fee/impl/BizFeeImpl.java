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
        if (StringUtils.isNull(bizFeeMstDTO.getFeeUuid())) {
            //등록
            this.executeAdd(bizFeeMstDTO);

            BizFeeHisDTO bizFeeHisDTO = BizFeeHisDTO.builder()
                    .feeUuid(bizFeeMstDTO.getFeeUuid())
                    .changeTypCd("C")
                    .build();
            this.executeAddHis(bizFeeHisDTO);
        } else {
            if (this.findOne(bizFeeMstDTO.getFeeUuid()) != null) {
                //수정
                this.executeModify(bizFeeMstDTO);

                BizFeeHisDTO bizFeeHisDTO = BizFeeHisDTO.builder()
                        .feeUuid(bizFeeMstDTO.getFeeUuid())
                        .changeTypCd("U")
                        .build();
                this.executeAddHis(bizFeeHisDTO);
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
