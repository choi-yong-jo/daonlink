package com.daon.pjt.biz.common.bbs.qna.mapper;

import com.daon.pjt.biz.common.bbs.qna.dto.BizQnaDTO;
import com.daon.pjt.biz.common.bbs.qna.dto.BizSrchQnaDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizQnaMapper {

    /**
     * QNA 단건 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    BizQnaDTO selectOne(BizSrchQnaDTO bizSrchQnaDTO);

    /**
     * QNA 다건 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    List<BizQnaDTO> selectList(BizSrchQnaDTO bizSrchQnaDTO);

    /**
     * QNA 건수 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    Integer count(BizSrchQnaDTO bizSrchQnaDTO);

    /**
     * QNA 건수 조회 by Uuid
     *
     * @param qnaUuid
     * @return
     */
    Integer countByUuid(String qnaUuid);

    /**
     * QNA 추가
     *
     * @param bizQnaDTO
     * @return
     */
    Integer insert(BizQnaDTO bizQnaDTO);

    /**
     * QNA 수정
     *
     * @param bizQnaDTO
     * @return
     */
    Integer update(BizQnaDTO bizQnaDTO);
}
