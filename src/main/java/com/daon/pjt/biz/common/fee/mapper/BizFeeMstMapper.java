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
     * SELECT
     *
     * @param bizSrchFeeMstDTO
     * @return
     */
    List<BizFeeMstDTO> selectList(BizSrchFeeMstDTO bizSrchFeeMstDTO);

    /**
     * 타입별 중복일자조회
     *
     * @param bizFeeMstDTO
     * @return
     */
    BizFeeMstDTO selectOneByTypCdAndSttDtDup(BizFeeMstDTO bizFeeMstDTO);

    /**
     * 타입별 이후건조회
     *
     * @param bizFeeMstDTO
     * @return
     */
    BizFeeMstDTO selectOneByTypCdAndSttDtPost(BizFeeMstDTO bizFeeMstDTO);

    /**
     * 타입별 이전건조회
     *
     * @param bizFeeMstDTO
     * @return
     */
    BizFeeMstDTO selectOneByTypCdAndSttDtPre(BizFeeMstDTO bizFeeMstDTO);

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
