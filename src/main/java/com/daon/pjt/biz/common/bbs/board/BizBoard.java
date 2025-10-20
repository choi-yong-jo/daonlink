package com.daon.pjt.biz.common.bbs.board;

import com.daon.pjt.biz.common.bbs.board.dto.BizBoardDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;

import java.util.List;

public interface BizBoard {

    /**
     * 게시글 단건 조회
     *
     * @param boardUuid
     * @return
     */
    BizBoardDTO findOne(String boardUuid);

    /**
     * 게시글 다건 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    List<BizBoardDTO> findList(BizSrchBoardDTO bizSrchBoardDTO);

    /**
     * 게시글 건수 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    Integer count(BizSrchBoardDTO bizSrchBoardDTO);

    /**
     * 게시글 저장 (추가 + 수정)
     *
     * @param bizBoardDTO
     * @return
     */
    String executeSave(BizBoardDTO bizBoardDTO);

    /**
     * 게시글 추가
     *
     * @param bizBoardDTO
     * @return
     */
    String executeAdd(BizBoardDTO bizBoardDTO);

    /**
     * 게시글 수정
     *
     * @param bizBoardDTO
     * @return
     */
    String executeModify(BizBoardDTO bizBoardDTO);

    /**
     * 게시글 삭제
     *
     * @param boardUuid
     * @param modrUuid
     */
    void executeRemove(String boardUuid, String modrUuid);

}
