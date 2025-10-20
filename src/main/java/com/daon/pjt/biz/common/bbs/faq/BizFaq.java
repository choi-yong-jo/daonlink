package com.daon.pjt.biz.common.bbs.faq;

import com.daon.pjt.biz.common.bbs.faq.dto.BizFaqDTO;
import com.daon.pjt.biz.common.bbs.faq.dto.BizSrchFaqDTO;

import java.util.List;

public interface BizFaq {

    /**
     * FAQ 단건 조회
     *
     * @param faqUuid
     * @return
     */
    BizFaqDTO findOne(String faqUuid);

    /**
     * FAQ 다건 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    List<BizFaqDTO> findList(BizSrchFaqDTO bizSrchFaqDTO);

    /**
     * FAQ 건수 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    Integer count(BizSrchFaqDTO bizSrchFaqDTO);

    /**
     * FAQ 저장 (추가 + 수정)
     *
     * @param bizFaqDTO
     * @return
     */
    String executeSave(BizFaqDTO bizFaqDTO);

    /**
     * FAQ 추가
     *
     * @param bizFaqDTO
     * @return
     */
    String executeAdd(BizFaqDTO bizFaqDTO);

    /**
     * FAQ 수정
     *
     * @param bizFaqDTO
     * @return
     */
    String executeModify(BizFaqDTO bizFaqDTO);

    /**
     * FAQ 삭제
     *
     * @param faqUuid
     * @param modrUuid
     */
    void executeRemove(String faqUuid, String modrUuid);

}
