package com.daon.pjt.biz.common.fee.mapper;

import com.daon.pjt.biz.common.fee.dto.BizFeeMstDTO;
import com.daon.pjt.biz.common.fee.dto.BizSrchFeeMstDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizFeeMstMapper {
    /**
     * SELECT 단건
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    BizFeeMstDTO selectOne(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    /**
     * SELECT 단건
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    List<BizFeeMstDTO> selectList(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    /**
     * SELECT
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    Integer count(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    /**
     * INSERT
     *
     * @param bizFeeMstDTO
     */
    void insert(BizFeeMstDTO bizFeeMstDTO);

    /**
     * UPDATE
     *
     * @param bizFeeMstDTO
     */
    void update(BizFeeMstDTO bizFeeMstDTO);

}
