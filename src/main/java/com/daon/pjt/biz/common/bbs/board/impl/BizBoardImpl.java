package com.daon.pjt.biz.common.bbs.board.impl;

import com.daon.pjt.biz.common.bbs.board.BizBoard;
import com.daon.pjt.biz.common.bbs.board.dto.BizBoardDTO;
import com.daon.pjt.biz.common.bbs.board.dto.BizSrchBoardDTO;
import com.daon.pjt.biz.common.bbs.board.mapper.BizBoardMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.daon.pjt.core.utils.StringUtils.isNull;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizBoardImpl implements BizBoard {

    private final BizBoardMapper bizBoardMapper;

    /**
     * 게시글 단건 조회
     *
     * @param boardUuid
     * @return
     */
    @Override
    public BizBoardDTO findOne(String boardUuid) {
        return bizBoardMapper.selectOne(BizSrchBoardDTO.builder()
                .boardUuid(boardUuid)
                .build());
    }

    /**
     * 게시글 다건 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    @Override
    public List<BizBoardDTO> findList(BizSrchBoardDTO bizSrchBoardDTO) {
        return bizBoardMapper.selectList(bizSrchBoardDTO);
    }

    /**
     * 게시글 건수 조회
     *
     * @param bizSrchBoardDTO
     * @return
     */
    @Override
    public Integer count(BizSrchBoardDTO bizSrchBoardDTO) {
        return bizBoardMapper.count(bizSrchBoardDTO);
    }

    /**
     * 게시글 저장 (추가 + 수정)
     *
     * @param bizBoardDTO
     * @return
     */
    @Override
    public String executeSave(BizBoardDTO bizBoardDTO) {
        String boardUuid = bizBoardDTO.getBoardUuid();

        if (isNull(boardUuid)) {
            return executeAdd(bizBoardDTO);
        } else if (bizBoardMapper.countByUuid(boardUuid) > 0) {
            return executeModify(bizBoardDTO);
        } else {
            throw new RuntimeException("[ERROR] 게시글 저장 실패: 유효하지 않은 boardUuid.");
        }
    }

    /**
     * 게시글 추가
     *
     * @param bizBoardDTO
     * @return
     */
    @Override
    public String executeAdd(BizBoardDTO bizBoardDTO) {
        int result = bizBoardMapper.insert(bizBoardDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] 게시글 등록 실패.");
        }
        return bizBoardDTO.getBoardUuid();
    }

    /**
     * 게시글 수정
     *
     * @param bizBoardDTO
     * @return
     */
    @Override
    public String executeModify(BizBoardDTO bizBoardDTO) {
        int result = bizBoardMapper.update(bizBoardDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] 게시글 수정 실패.");
        }
        return bizBoardDTO.getBoardUuid();
    }

    /**
     * 게시글 삭제
     *
     * @param boardUuid
     * @param modrUuid
     */
    @Override
    public void executeRemove(String boardUuid, String modrUuid) {
        bizBoardMapper.update(BizBoardDTO.builder()
                .boardUuid(boardUuid)
                .delYn("Y")
                .modrUuid(modrUuid)
                .build());
    }
}
