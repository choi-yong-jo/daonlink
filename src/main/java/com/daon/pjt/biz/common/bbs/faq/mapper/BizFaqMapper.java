package com.daon.pjt.biz.common.bbs.faq.mapper;

import com.daon.pjt.biz.common.bbs.faq.dto.BizFaqDTO;
import com.daon.pjt.biz.common.bbs.faq.dto.BizSrchFaqDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizFaqMapper {

    /**
     * FAQ 단건 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    BizFaqDTO selectOne(BizSrchFaqDTO bizSrchFaqDTO);

    /**
     * FAQ 다건 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    List<BizFaqDTO> selectList(BizSrchFaqDTO bizSrchFaqDTO);

    /**
     * FAQ 건수 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    Integer count(BizSrchFaqDTO bizSrchFaqDTO);

    /**
     * FAQ 건수 조회 by Uuid
     *
     * @param faqUuid
     * @return
     */
    Integer countByUuid(String faqUuid);

    /**
     * FAQ 추가
     *
     * @param bizFaqDTO
     * @return
     */
    Integer insert(BizFaqDTO bizFaqDTO);

    /**
     * FAQ 수정
     *
     * @param bizFaqDTO
     * @return
     */
    Integer update(BizFaqDTO bizFaqDTO);
}
