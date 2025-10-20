package com.daon.pjt.biz.common.bbs.qna.impl;

import com.daon.pjt.biz.common.bbs.qna.BizQna;
import com.daon.pjt.biz.common.bbs.qna.dto.BizQnaDTO;
import com.daon.pjt.biz.common.bbs.qna.dto.BizSrchQnaDTO;
import com.daon.pjt.biz.common.bbs.qna.mapper.BizQnaMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.daon.pjt.core.utils.StringUtils.isNull;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizQnaImpl implements BizQna {

    private final BizQnaMapper bizQnaMapper;

    /**
     * QNA 단건 조회
     *
     * @param qnaUuid
     * @return
     */
    @Override
    public BizQnaDTO findOne(String qnaUuid) {
        return bizQnaMapper.selectOne(BizSrchQnaDTO.builder()
                .qnaUuid(qnaUuid)
                .build());
    }

    /**
     * QNA 다건 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    @Override
    public List<BizQnaDTO> findList(BizSrchQnaDTO bizSrchQnaDTO) {
        return bizQnaMapper.selectList(bizSrchQnaDTO);
    }

    /**
     * QNA 건수 조회
     *
     * @param bizSrchQnaDTO
     * @return
     */
    @Override
    public Integer count(BizSrchQnaDTO bizSrchQnaDTO) {
        return bizQnaMapper.count(bizSrchQnaDTO);
    }

    /**
     * QNA 저장 (추가 + 수정)
     *
     * @param bizQnaDTO
     * @return
     */
    @Override
    public String executeSave(BizQnaDTO bizQnaDTO) {
        String qnaUuid = bizQnaDTO.getQnaUuid();

        if (isNull(qnaUuid)) {
            return executeAdd(bizQnaDTO);
        } else if (bizQnaMapper.countByUuid(qnaUuid) > 0) {
            return executeModify(bizQnaDTO);
        } else {
            throw new RuntimeException("[ERROR] QNA 저장 실패: 유효하지 않은 qnaUuid.");
        }
    }

    /**
     * QNA 추가
     *
     * @param bizQnaDTO
     * @return
     */
    @Override
    public String executeAdd(BizQnaDTO bizQnaDTO) {
        int result = bizQnaMapper.insert(bizQnaDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] QNA 등록 실패.");
        }
        return bizQnaDTO.getQnaUuid();
    }

    /**
     * QNA 수정
     *
     * @param bizQnaDTO
     * @return
     */
    @Override
    public String executeModify(BizQnaDTO bizQnaDTO) {
        int result = bizQnaMapper.update(bizQnaDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] QNA 수정 실패.");
        }
        return bizQnaDTO.getQnaUuid();
    }

    /**
     * QNA 삭제
     *
     * @param qnaUuid
     * @param modrUuid
     */
    @Override
    public void executeRemove(String qnaUuid, String modrUuid) {
        bizQnaMapper.update(BizQnaDTO.builder()
                .qnaUuid(qnaUuid)
                .delYn("Y")
                .modrUuid(modrUuid)
                .build());
    }
}
