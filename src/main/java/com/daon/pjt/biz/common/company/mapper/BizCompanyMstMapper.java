package com.daon.pjt.biz.common.company.mapper;

import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCompanyMstMapper {
    /**
     * SELECT
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    List<BizCompanyMstDTO> select(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

    /**
     * SELECT
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    Integer count(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

    /**
     * INSERT
     *
     * @param bizCompanyMstDTO
     */
    void insert(BizCompanyMstDTO bizCompanyMstDTO);

    /**
     * UPDATE
     *
     * @param bizCompanyMstDTO
     */
    void update(BizCompanyMstDTO bizCompanyMstDTO);

}
