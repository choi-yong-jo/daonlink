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
     * @throws Exception
     */
    List<BizCompanyMstDTO> select(BizSrchCompanyMstDTO pBizSrchCompanyMstDTO) throws Exception;

    /**
     * 전체 SELECT
     *
     * @return
     * @throws Exception
     */
    List<BizCompanyMstDTO> selectAll() throws Exception;

    /**
     * INSERT
     *
     * @param pBizCompanyMstDTO
     * @throws Exception
     */
    void insert(BizCompanyMstDTO pBizCompanyMstDTO) throws Exception;

    /**
     * UPDATE
     *
     * @param pBizCompanyMstDTO
     * @throws Exception
     */
    void update(BizCompanyMstDTO pBizCompanyMstDTO) throws Exception;

    /**
     * DELETE
     *
     * @param pBizCompanyMstDTO
     * @throws Exception
     */
    void delete(BizCompanyMstDTO pBizCompanyMstDTO) throws Exception;

}
