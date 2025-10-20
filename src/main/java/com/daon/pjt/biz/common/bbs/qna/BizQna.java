package com.daon.pjt.biz.common.bbs.qna;

import com.daon.pjt.biz.common.bbs.qna.dto.BizQnaDTO;
import com.daon.pjt.biz.common.bbs.qna.dto.BizSrchQnaDTO;

import java.util.List;

public interface BizQna {

    /**
     * QNA 단건 조회
     *
     * @param qnaUuid
     * @return
     */
    BizQnaDTO findOne(String qnaUuid);

    /**
     * QNA 다건 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    List<BizQnaDTO> findList(BizSrchQnaDTO bizSrchQnaDTO);

    /**
     * QNA 건수 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    Integer count(BizSrchQnaDTO bizSrchQnaDTO);

    /**
     * QNA 저장 (추가 + 수정)
     *
     * @param bizQnaDTO
     * @return
     */
    String executeSave(BizQnaDTO bizQnaDTO);

    /**
     * QNA 추가
     *
     * @param bizQnaDTO
     * @return
     */
    String executeAdd(BizQnaDTO bizQnaDTO);

    /**
     * QNA 수정
     *
     * @param bizQnaDTO
     * @return
     */
    String executeModify(BizQnaDTO bizQnaDTO);

    /**
     * QNA 삭제
     *
     * @param qnaUuid
     * @param modrUuid
     */
    void executeRemove(String qnaUuid, String modrUuid);
}
