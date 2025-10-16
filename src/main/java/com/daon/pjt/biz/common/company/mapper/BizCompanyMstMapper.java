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
     * @param pBizSrchCompanyMstDTO
     * @return
     */
    List<BizCompanyMstDTO> select(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO);

    /**
     * 전체 SELECT
     *
     * @return
     */
    List<BizCompanyMstDTO> selectAll();

    /**
     * INSERT
     *
     * @param pBizCompanyMstDTO
     */
    void insert(BizCompanyMstDTO pBizCompanyMstDTO);

    /**
     * UPDATE
     *
     * @param pBizCompanyMstDTO
     */
    void update(BizCompanyMstDTO pBizCompanyMstDTO);

    /**
     * DELETE
     *
     * @param pBizCompanyMstDTO
     */
    void delete(BizCompanyMstDTO pBizCompanyMstDTO);

}
