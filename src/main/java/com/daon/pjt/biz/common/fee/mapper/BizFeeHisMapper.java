package com.daon.pjt.biz.common.fee.mapper;

import com.daon.pjt.biz.common.fee.dto.BizFeeHisDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeHisDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizFeeHisMapper {

    /**
     * SELECT
     *
     * @param bizSrchFeeHisDTO
     * @return
     */
    List<BizFeeHisDTO> selectList(BizSrchFeeHisDTO bizSrchFeeHisDTO);

    /**
     * SELECT
     *
     * @param bizSrchFeeHisDTO
     * @return
     */
    Integer count(BizSrchFeeHisDTO bizSrchFeeHisDTO);

    /**
     * INSERT
     *
     * @param bizFeeHisDTO
     */
    void insert(BizFeeHisDTO bizFeeHisDTO);

}
