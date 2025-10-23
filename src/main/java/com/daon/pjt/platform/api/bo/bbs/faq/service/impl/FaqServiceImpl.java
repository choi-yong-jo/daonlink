package com.daon.pjt.platform.api.bo.bbs.faq.service.impl;

import com.daon.pjt.biz.common.bbs.faq.BizFaq;
import com.daon.pjt.biz.common.bbs.faq.dto.BizFaqDTO;
import com.daon.pjt.biz.common.bbs.faq.dto.BizSrchFaqDTO;
import com.daon.pjt.core.config.exception.BadRequestException;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.FaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.FaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.req.ReqSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResFaqListDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResRemoveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.dto.res.ResSaveFaqDTO;
import com.daon.pjt.platform.api.bo.bbs.faq.service.FaqService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.Optional.ofNullable;

/**
 * FAQ
 *
 * @author 강석원
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-20	강석원				최초 작성
 * </pre>
 * @since 2025-10-20
 */
@Slf4j
@Service(value = "BackofficeFaqServiceImpl")
@RequiredArgsConstructor
public class FaqServiceImpl implements FaqService {

    private final BizFaq bizFaq;

    /**
     * 게시판관리 > FAQ > 조회
     * FAQ 목록 조회
     *
     * @param reqFaqListDTO
     * @return
     */
    @Override
    public ResFaqListDTO getFaqManageList(ReqFaqListDTO reqFaqListDTO) {
        BizSrchFaqDTO bizSrchFaqDTO = BizSrchFaqDTO.builder()
                .faqCtgryCd(reqFaqListDTO.getFaqCtgryCd())
                .viewYn("Y")
                .srchSttDt(reqFaqListDTO.getSrchSttDt())
                .srchStpDt(reqFaqListDTO.getSrchStpDt())
                .question(reqFaqListDTO.getSrchQuestion())
                .crtrNm(reqFaqListDTO.getSrchCrtrNm())
                .offset(reqFaqListDTO.getOffset())
                .limit(reqFaqListDTO.getLimit())
                .build();

        List<FaqDTO> faqDTOs = bizFaq.findList(bizSrchFaqDTO).stream()
                .map(bizFaqDTO -> FaqDTO.builder()
                        .faqUuid(bizFaqDTO.getFaqUuid())
                        .faqCtgryCdNm(bizFaqDTO.getFaqCtgryCdNm())
                        .question(bizFaqDTO.getQuestion())
                        .crtrNm(bizFaqDTO.getCrtrNm())
                        .crtnDt(bizFaqDTO.getCrtnDt())
                        .build())
                .toList();

        Integer totalCount = bizFaq.count(bizSrchFaqDTO);

        return ResFaqListDTO.builder()
                .totalCount(totalCount)
                .faqList(faqDTOs)
                .build();
    }

    /**
     * 게시판관리 > FAQ > 상세 조회
     * FAQ 상세 조회
     *
     * @param reqFaqDetailDTO
     * @return
     */
    @Override
    public ResFaqDetailDTO getFaqDetail(ReqFaqDetailDTO reqFaqDetailDTO) {
        BizFaqDTO bizFaqDTO = ofNullable(bizFaq.findOne(reqFaqDetailDTO.getSrchFaqUuid()))
                .orElseThrow(() -> new BadRequestException("[ERROR] 존재하지 않는 FAQ입니다. faqUuid=" + reqFaqDetailDTO.getSrchFaqUuid()));

        FaqDetailDTO faqDetailDTO = FaqDetailDTO.builder()
                .faqUuid(bizFaqDTO.getFaqUuid())
                .faqCtgryCd(bizFaqDTO.getFaqCtgryCd())
                .viewYn(bizFaqDTO.getViewYn())
                .question(bizFaqDTO.getQuestion())
                .answer(bizFaqDTO.getAnswer())
                .build();

        return ResFaqDetailDTO.builder()
                .faqDetail(faqDetailDTO)
                .build();
    }

    /**
     * 게시판관리 > FAQ > 등록/수정
     * FAQ 등록/수정 처리
     *
     * @param reqSaveFaqDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResSaveFaqDTO saveFaqMng(ReqSaveFaqDTO reqSaveFaqDTO, String modrUuid) {
        BizFaqDTO bizFaqDTO = BizFaqDTO.builder()
                .faqUuid(reqSaveFaqDTO.getFaqUuid())
                .faqCtgryCd(reqSaveFaqDTO.getFaqCtgryCd())
                .viewYn(reqSaveFaqDTO.getViewYn())
                .question(reqSaveFaqDTO.getQuestion())
                .answer(reqSaveFaqDTO.getAnswer())
                .crtrUuid(modrUuid)
                .modrUuid(modrUuid)
                .build();

        String faqUuid = bizFaq.executeSave(bizFaqDTO);

        return ResSaveFaqDTO.builder()
                .faqUuid(faqUuid)
                .build();
    }

    /**
     * 게시판관리 > FAQ > 삭제
     * FAQ 삭제 처리
     *
     * @param reqRemoveFaqDTO
     * @param modrUuid
     * @return
     */
    @Override
    public ResRemoveFaqDTO removeFaq(ReqRemoveFaqDTO reqRemoveFaqDTO, String modrUuid) {
        reqRemoveFaqDTO.getFaqUuidList()
                .forEach(faqUuid -> bizFaq.executeRemove(faqUuid, modrUuid));

        return ResRemoveFaqDTO.builder()
                .faqUuidList(reqRemoveFaqDTO.getFaqUuidList())
                .build();
    }
}
