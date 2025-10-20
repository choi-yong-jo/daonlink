package com.daon.pjt.biz.common.company.mapper;

import com.daon.pjt.biz.common.company.dto.BizCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyHisDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCompanyHisMapper {

    /**
     * SELECT
     *
     * @param bizSrchCompanyHisDTO
     * @return
     */
    List<BizCompanyHisDTO> selectList(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    /**
     * SELECT
     *
     * @param bizSrchCompanyHisDTO
     * @return
     */
    Integer count(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    /**
     * INSERT
     *
     * @param bizCompanyHisDTO
     */
    void insert(BizCompanyHisDTO bizCompanyHisDTO);

}
