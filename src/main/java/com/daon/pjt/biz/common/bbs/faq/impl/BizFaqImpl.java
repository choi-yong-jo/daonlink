package com.daon.pjt.biz.common.bbs.faq.impl;

import com.daon.pjt.biz.common.bbs.faq.BizFaq;
import com.daon.pjt.biz.common.bbs.faq.dto.BizFaqDTO;
import com.daon.pjt.biz.common.bbs.faq.dto.BizSrchFaqDTO;
import com.daon.pjt.biz.common.bbs.faq.mapper.BizFaqMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.daon.pjt.core.utils.StringUtils.isNull;

@Slf4j
@Service
@RequiredArgsConstructor
public class BizFaqImpl implements BizFaq {

    private final BizFaqMapper bizFaqMapper;

    /**
     * FAQ 단건 조회
     *
     * @param faqUuid
     * @return
     */
    @Override
    public BizFaqDTO findOne(String faqUuid) {
        return bizFaqMapper.selectOne(BizSrchFaqDTO.builder()
                .faqUuid(faqUuid)
                .build());
    }

    /**
     * FAQ 다건 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    @Override
    public List<BizFaqDTO> findList(BizSrchFaqDTO bizSrchFaqDTO) {
        return bizFaqMapper.selectList(bizSrchFaqDTO);
    }

    /**
     * FAQ 건수 조회
     *
     * @param bizSrchFaqDTO
     * @return
     */
    @Override
    public Integer count(BizSrchFaqDTO bizSrchFaqDTO) {
        return bizFaqMapper.count(bizSrchFaqDTO);
    }

    /**
     * FAQ 저장 (추가 + 수정)
     *
     * @param bizFaqDTO
     * @return
     */
    @Override
    public String executeSave(BizFaqDTO bizFaqDTO) {
        String faqUuid = bizFaqDTO.getFaqUuid();

        if (isNull(faqUuid)) {
            return executeAdd(bizFaqDTO);
        } else if (bizFaqMapper.countByUuid(faqUuid) > 0) {
            return executeModify(bizFaqDTO);
        } else {
            throw new RuntimeException("[ERROR] FAQ 저장 실패: 유효하지 않은 faqUuid.");
        }
    }

    /**
     * FAQ 추가
     *
     * @param bizFaqDTO
     * @return
     */
    @Override
    public String executeAdd(BizFaqDTO bizFaqDTO) {
        int result = bizFaqMapper.insert(bizFaqDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] FAQ 등록 실패.");
        }
        return bizFaqDTO.getFaqUuid();
    }

    /**
     * FAQ 수정
     *
     * @param bizFaqDTO
     * @return
     */
    @Override
    public String executeModify(BizFaqDTO bizFaqDTO) {
        int result = bizFaqMapper.update(bizFaqDTO);
        if (result < 1) {
            throw new RuntimeException("[ERROR] FAQ 수정 실패.");
        }
        return bizFaqDTO.getFaqUuid();
    }

    /**
     * FAQ 삭제
     *
     * @param faqUuid
     * @param modrUuid
     */
    @Override
    public void executeRemove(String faqUuid, String modrUuid) {
        bizFaqMapper.update(BizFaqDTO.builder()
                .faqUuid(faqUuid)
                .delYn("Y")
                .modrUuid(modrUuid)
                .build());
    }
}
