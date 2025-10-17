package com.daon.pjt.biz.common.company.mapper;

import com.daon.pjt.biz.common.company.dto.BizCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizCompanyMstDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyHisDTO;
import com.daon.pjt.biz.common.company.dto.BizSrchCompanyMstDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizCompanyMstMapper {
    /**
     * SELECT 단건
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    BizCompanyMstDTO selectOne(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

    /**
     * SELECT 단건
     *
     * @param bizSrchCompanyMstDTO
     * @return
     */
    List<BizCompanyMstDTO> selectList(BizSrchCompanyMstDTO bizSrchCompanyMstDTO);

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

    List<BizCompanyHisDTO> selectHisList(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    Integer countHis(BizSrchCompanyHisDTO bizSrchCompanyHisDTO);

    void insertHis(BizCompanyHisDTO bizCompanyHisDTO);
}
