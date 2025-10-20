package com.daon.pjt.biz.common.bbs.board.mapper;

import com.daon.pjt.biz.common.bbs.board.dto.BizBoardDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BizBoardMapper {

    /**
     * 게시글 단건 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    BizBoardDTO selectOne(BizSrchBoardDTO bizSrchBoardDTO);

    /**
     * 게시글 다건 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    List<BizBoardDTO> selectList(BizSrchBoardDTO bizSrchBoardDTO);

    /**
     * 게시글 건수 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    Integer count(BizSrchBoardDTO bizSrchBoardDTO);

    /**
     * 게시글 건수 조회 by Uuid
     *
     * @param boardUuid
     * @return
     */
    Integer countByUuid(String boardUuid);

    /**
     * 게시글 추가
     *
     * @param bizBoardDTO
     * @return
     */
    Integer insert(BizBoardDTO bizBoardDTO);

    /**
     * 게시글 수정
     *
     * @param bizBoardDTO
     * @return
     */
    Integer update(BizBoardDTO bizBoardDTO);
}
